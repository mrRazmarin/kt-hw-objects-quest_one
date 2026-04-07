import classes.Comments
import classes.Copyright
import classes.Likes
import classes.View
import classes.interfaces.Attachment

data class Post(
    var id: Int = 0,
    val ownerId: Int,
    val createdBy: Int,
    val date: Int,
    val text: String,
    val replyOwnerId: Int,
    val comments: Comments?,
    val copyright: Copyright,
    val likes: Likes,
    val views: View?,
    val attachments: Array<Attachment>
)