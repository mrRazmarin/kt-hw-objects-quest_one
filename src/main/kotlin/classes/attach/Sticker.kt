package classes.attach

import classes.Image
import classes.interfaces.Attachment

class Sticker(
    val productId: Int,
    val stickerId: Int,
    val images: Array<Image>,
    val imagesWithBackground: Array<Image>
)

class AttachmentSticker(type: String, val sticker: Sticker) : Attachment("sticker")