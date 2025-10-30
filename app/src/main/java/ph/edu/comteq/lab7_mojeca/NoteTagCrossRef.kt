package ph.edu.comteq.lab7_mojeca

import androidx.room.Entity

@Entity(
    tableName = "note_tag_cross_ref",
    primaryKeys = ["note_id", "tag_id"]
)
data class NoteTagCrossRef(
    val note_id: Int,
    val tag_id: Int
)
