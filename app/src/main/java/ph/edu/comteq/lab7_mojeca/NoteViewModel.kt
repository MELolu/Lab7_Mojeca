package ph.edu.comteq.lab7_mojeca

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {
    private val noteDao: NoteDao = AppDatabase.getDatabase(application).noteDao()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    val allNotes: Flow<List<Note>> = searchQuery.flatMapLatest { query ->
        if (query.isEmpty()) {
            noteDao.getAllNotes()
        } else {
            noteDao.searchNotes(query)
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun clearSearch() {
        _searchQuery.value = ""
    }

    fun insert(note: Note) = viewModelScope.launch { noteDao.insertNote(note) }
    fun update(note: Note) = viewModelScope.launch { noteDao.updateNote(note) }
    fun delete(note: Note) = viewModelScope.launch { noteDao.deleteNote(note) }

    val allNotesWithTags: Flow<List<NoteWithTags>> = noteDao.getNotesWithTags()

    suspend fun getNoteById(id: Int): Note? = noteDao.getNoteById(id)
    suspend fun getNoteWithTags(noteId: Int): NoteWithTags? = noteDao.getNoteWithTags(noteId)

    fun insertTag(tag: Tag) = viewModelScope.launch { noteDao.insertTag(tag) }
    fun updateTag(tag: Tag) = viewModelScope.launch { noteDao.updateTag(tag) }
    fun deleteTag(tag: Tag) = viewModelScope.launch { noteDao.deleteTag(tag) }

    fun addTagToNote(noteId: Int, tagId: Int) = viewModelScope.launch {
        noteDao.insertNoteTagCrossRef(NoteTagCrossRef(noteId, tagId))
    }

    fun removeTagFromNote(noteId: Int, tagId: Int) = viewModelScope.launch {
        noteDao.deleteNoteTagCrossRef(NoteTagCrossRef(noteId, tagId))
    }

    fun getNotesWithTag(tagId: Int): Flow<List<Note>> = noteDao.getNotesWithTag(tagId)
}
