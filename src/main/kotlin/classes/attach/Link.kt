package classes.attach

import classes.Photo
import classes.Product
import classes.RedirectButton
import classes.interfaces.Attachment

class Link(
    val url: String,
    val title: String,
    val caption: String,
    val description: String,
    val photo: Photo,
    val product: Product,
    val button: RedirectButton,
    val previewPage: String,
    val previewUrl: String
)

class AttachmentLink(type: String, val link: Link): Attachment("link")