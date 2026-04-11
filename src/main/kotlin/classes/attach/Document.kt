package classes.attach

import classes.Preview
import classes.interfaces.Attachment


class Document(
    val id: Int,
    val ownerId: Int,
    val title: String,
    val size: Int,
    val ext: String,
    val url: String,
    val date: Int,
    val type: Int,
    val preview: Preview
)

class AttachmentDocument(type: String, val document: Document): Attachment("document")