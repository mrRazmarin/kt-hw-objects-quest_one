package classes.attach

import classes.interfaces.Attachment

class Note(
    val id: Int,
    val ownerId: Int,
    val title: String,
    val text: String,
    val date: Int,
    val comments: Int,
    val readComments: Int,
    val viewUrl: String
)

class AttachmentNote(type: String, val note: Note): Attachment("note")