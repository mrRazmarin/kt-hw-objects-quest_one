import classes.*
import classes.attach.AttachmentAudio
import classes.attach.AttachmentDocument
import classes.attach.Audio
import classes.attach.Document
import classes.exception.PostNotFoundException
import org.junit.After
import org.junit.Test
import kotlin.test.assertEquals


class WallServiceTest {

    @Test
    fun addTest() {
        val postOne = WallService.add(
            Post(
                id = 11,
                ownerId = 1,
                createdBy = 1,
                date = 2026_01_01,
                text = "Hello",
                replyOwnerId = 1,
                comments = Comments(
                    count = 3,
                    canPost = true,
                    groupsCanPost = false,
                    canClose = true,
                    canOpen = false
                ),
                copyright = Copyright(
                    id = 1,
                    link = "link_test",
                    name = "Name_test",
                    type = "Type_test"
                ),
                likes = Likes(
                    count = 4,
                    userLikes = true,
                    canLikes = false,
                    canPublish = true
                ),
                views = View(
                    count = 1000
                ),
                attachments = listOf(
                    AttachmentAudio("audio", Audio(
                        id = 456789012,
                        ownerId = 123456,
                        artist = "Imagine Dragons",
                        title = "Believer",
                        duration = 204,
                        url = "https://cs1-50v4.vkuseraudio.net/something.mp3",
                        lyricsId = 9876543,
                        albumId = 55,
                        genreId = 18,
                        date = 1672531200,
                        noSearch = false,
                        isHq = true
                    )),
                    AttachmentDocument(type = "document", Document(
                        id = 987123456,
                        ownerId = 123456,
                        title = "Project_Specifications_v2.pdf",
                        size = 2048576,
                        ext = "pdf",
                        url = "https://vk.com/doc123456_987123456",
                        date = 1677648000,
                        type = 1,
                        preview = Preview(
                            photo = Photo(
                                sizes = 604
                            ),
                            graffiti = Graffiti(
                                src = "https://vk.com/graffiti/test.png",
                                width = 400,
                                height = 300
                            ),
                            audioMessage = AudioMessage(
                                duration = 15,
                                waveform = arrayOf(
                                    10,
                                    25,
                                    40,
                                    35,
                                    20,
                                    5,
                                    15,
                                    30,
                                    45,
                                    20,
                                    5
                                ),
                                linkOgg = "https://vk.com/voice/msg.ogg",
                                linkMp3 = "https://vk.com/voice/msg.mp3"
                            )
                        )
                    ))
                )
            )
        )

        val postTwo = WallService.add(
            Post(
                id = 15,
                ownerId = 2,
                createdBy = 2,
                date = 2026_01_01,
                text = "Hello",
                replyOwnerId = 2,
                comments = Comments(
                    count = 4,
                    canPost = false,
                    groupsCanPost = true,
                    canClose = false,
                    canOpen = true
                ),
                copyright = Copyright(
                    id = 1,
                    link = "link_test",
                    name = "Name_test",
                    type = "Type_test"
                ),
                likes = Likes(
                    count = 4,
                    userLikes = true,
                    canLikes = false,
                    canPublish = true
                ),
                views = View(
                    count = 10000
                ),
                attachments = listOf(
                    AttachmentAudio("audio", Audio(
                        id = 456789012,
                        ownerId = 123456,
                        artist = "Imagine Dragons",
                        title = "Believer",
                        duration = 204,
                        url = "https://cs1-50v4.vkuseraudio.net/something.mp3",
                        lyricsId = 9876543,
                        albumId = 55,
                        genreId = 18,
                        date = 1672531200,
                        noSearch = false,
                        isHq = true
                    )),
                    AttachmentDocument(type = "document", Document(
                        id = 987123456,
                        ownerId = 123456,
                        title = "Project_Specifications_v2.pdf",
                        size = 2048576,
                        ext = "pdf",
                        url = "https://vk.com/doc123456_987123456",
                        date = 1677648000,
                        type = 1,
                        preview = Preview(
                            photo = Photo(
                                sizes = 604
                            ),
                            graffiti = Graffiti(
                                src = "https://vk.com/graffiti/test.png",
                                width = 400,
                                height = 300
                            ),
                            audioMessage = AudioMessage(
                                duration = 15,
                                waveform = arrayOf(
                                    10,
                                    25,
                                    40,
                                    35,
                                    20,
                                    5,
                                    15,
                                    30,
                                    45,
                                    20,
                                    5
                                ),
                                linkOgg = "https://vk.com/voice/msg.ogg",
                                linkMp3 = "https://vk.com/voice/msg.mp3"
                            )
                        )
                    ))
                )
            )
        )

        assertEquals(expected = 1, actual = postOne.id)
        assertEquals(expected = 2, actual = postTwo.id)
    }

    @Test
    fun updateExistsTest() {
        val postAdded = WallService.add(
            Post(
                id = 11,
                ownerId = 1,
                createdBy = 1,
                date = 2026_01_01,
                text = "Hello",
                replyOwnerId = 1,
                comments = Comments(
                    count = 3,
                    canPost = true,
                    groupsCanPost = false,
                    canClose = true,
                    canOpen = false
                ),
                copyright = Copyright(
                    id = 1,
                    link = "link_test",
                    name = "Name_test",
                    type = "Type_test"
                ),
                likes = Likes(
                    count = 4,
                    userLikes = true,
                    canLikes = false,
                    canPublish = true
                ),
                views = View(
                    count = 1000
                ),
                attachments = listOf(
                    AttachmentAudio("audio", Audio(
                        id = 456789012,
                        ownerId = 123456,
                        artist = "Imagine Dragons",
                        title = "Believer",
                        duration = 204,
                        url = "https://cs1-50v4.vkuseraudio.net/something.mp3",
                        lyricsId = 9876543,
                        albumId = 55,
                        genreId = 18,
                        date = 1672531200,
                        noSearch = false,
                        isHq = true
                    )),
                    AttachmentDocument(type = "document", Document(
                        id = 987123456,
                        ownerId = 123456,
                        title = "Project_Specifications_v2.pdf",
                        size = 2048576,
                        ext = "pdf",
                        url = "https://vk.com/doc123456_987123456",
                        date = 1677648000,
                        type = 1,
                        preview = Preview(
                            photo = Photo(
                                sizes = 604
                            ),
                            graffiti = Graffiti(
                                src = "https://vk.com/graffiti/test.png",
                                width = 400,
                                height = 300
                            ),
                            audioMessage = AudioMessage(
                                duration = 15,
                                waveform = arrayOf(
                                    10,
                                    25,
                                    40,
                                    35,
                                    20,
                                    5,
                                    15,
                                    30,
                                    45,
                                    20,
                                    5
                                ),
                                linkOgg = "https://vk.com/voice/msg.ogg",
                                linkMp3 = "https://vk.com/voice/msg.mp3"
                            )
                        )
                    ))
                )
            )
        )

        val updateEntity = Post(
            id = postAdded.id,
            ownerId = 1,
            createdBy = 1,
            date = 2026_01_01,
            text = "Hello world",
            replyOwnerId = 1,
            comments = Comments(
                count = 2,
                canPost = true,
                groupsCanPost = false,
                canClose = true,
                canOpen = false
            ),
            copyright = Copyright(
                id = 2,
                link = "link_test",
                name = "Name_test",
                type = "Type_test"
            ),
            likes = Likes(
                count = 2,
                userLikes = true,
                canLikes = false,
                canPublish = true
            ),
            views = View(
                count = 100_000
            ),
            attachments = listOf(
                AttachmentAudio("audio", Audio(
                    id = 456789012,
                    ownerId = 123456,
                    artist = "Imagine Dragons",
                    title = "Believer",
                    duration = 204,
                    url = "https://cs1-50v4.vkuseraudio.net/something.mp3",
                    lyricsId = 9876543,
                    albumId = 55,
                    genreId = 18,
                    date = 1672531200,
                    noSearch = false,
                    isHq = true
                )),
                AttachmentDocument(type = "document", Document(
                    id = 987123456,
                    ownerId = 123456,
                    title = "Project_Specifications_v2.pdf",
                    size = 2048576,
                    ext = "pdf",
                    url = "https://vk.com/doc123456_987123456",
                    date = 1677648000,
                    type = 1,
                    preview = Preview(
                        photo = Photo(
                            sizes = 604
                        ),
                        graffiti = Graffiti(
                            src = "https://vk.com/graffiti/test.png",
                            width = 400,
                            height = 300
                        ),
                        audioMessage = AudioMessage(
                            duration = 15,
                            waveform = arrayOf(
                                10,
                                25,
                                40,
                                35,
                                20,
                                5,
                                15,
                                30,
                                45,
                                20,
                                5
                            ),
                            linkOgg = "https://vk.com/voice/msg.ogg",
                            linkMp3 = "https://vk.com/voice/msg.mp3"
                        )
                    )
                ))
            )
        )

        val updateResult = WallService.update(updateEntity)

        assertEquals(expected = true, actual = updateResult)
    }

    @Test
    fun updateNotExistsTest() {
        val postAdded = WallService.add(
            Post(
                id = 11,
                ownerId = 1,
                createdBy = 1,
                date = 2026_01_01,
                text = "Hello",
                replyOwnerId = 1,
                comments = Comments(
                    count = 3,
                    canPost = true,
                    groupsCanPost = false,
                    canClose = true,
                    canOpen = false
                ),
                copyright = Copyright(
                    id = 1,
                    link = "link_test",
                    name = "Name_test",
                    type = "Type_test"
                ),
                likes = Likes(
                    count = 4,
                    userLikes = true,
                    canLikes = false,
                    canPublish = true
                ),
                views = View(
                    count = 1000
                ),
                attachments = listOf(
                    AttachmentAudio("audio", Audio(
                        id = 456789012,
                        ownerId = 123456,
                        artist = "Imagine Dragons",
                        title = "Believer",
                        duration = 204,
                        url = "https://cs1-50v4.vkuseraudio.net/something.mp3",
                        lyricsId = 9876543,
                        albumId = 55,
                        genreId = 18,
                        date = 1672531200,
                        noSearch = false,
                        isHq = true
                    )),
                    AttachmentDocument(type = "document", Document(
                        id = 987123456,
                        ownerId = 123456,
                        title = "Project_Specifications_v2.pdf",
                        size = 2048576,
                        ext = "pdf",
                        url = "https://vk.com/doc123456_987123456",
                        date = 1677648000,
                        type = 1,
                        preview = Preview(
                            photo = Photo(
                                sizes = 604
                            ),
                            graffiti = Graffiti(
                                src = "https://vk.com/graffiti/test.png",
                                width = 400,
                                height = 300
                            ),
                            audioMessage = AudioMessage(
                                duration = 15,
                                waveform = arrayOf(
                                    10,
                                    25,
                                    40,
                                    35,
                                    20,
                                    5,
                                    15,
                                    30,
                                    45,
                                    20,
                                    5
                                ),
                                linkOgg = "https://vk.com/voice/msg.ogg",
                                linkMp3 = "https://vk.com/voice/msg.mp3"
                            )
                        )
                    ))
                )
            )
        )

        val updateEntity = Post(
            id = 33,
            ownerId = 1,
            createdBy = 1,
            date = 2026_01_01,
            text = "Hello world",
            replyOwnerId = 1,
            comments = Comments(
                count = 2,
                canPost = true,
                groupsCanPost = false,
                canClose = true,
                canOpen = false
            ),
            copyright = Copyright(
                id = 2,
                link = "link_test",
                name = "Name_test",
                type = "Type_test"
            ),
            likes = Likes(
                count = 2,
                userLikes = true,
                canLikes = false,
                canPublish = true
            ),
            views = View(
                count = 100_000
            ),
            attachments = listOf(
                AttachmentAudio("audio", Audio(
                    id = 456789012,
                    ownerId = 123456,
                    artist = "Imagine Dragons",
                    title = "Believer",
                    duration = 204,
                    url = "https://cs1-50v4.vkuseraudio.net/something.mp3",
                    lyricsId = 9876543,
                    albumId = 55,
                    genreId = 18,
                    date = 1672531200,
                    noSearch = false,
                    isHq = true
                )),
                AttachmentDocument(type = "document", Document(
                    id = 987123456,
                    ownerId = 123456,
                    title = "Project_Specifications_v2.pdf",
                    size = 2048576,
                    ext = "pdf",
                    url = "https://vk.com/doc123456_987123456",
                    date = 1677648000,
                    type = 1,
                    preview = Preview(
                        photo = Photo(
                            sizes = 604
                        ),
                        graffiti = Graffiti(
                            src = "https://vk.com/graffiti/test.png",
                            width = 400,
                            height = 300
                        ),
                        audioMessage = AudioMessage(
                            duration = 15,
                            waveform = arrayOf(
                                10,
                                25,
                                40,
                                35,
                                20,
                                5,
                                15,
                                30,
                                45,
                                20,
                                5
                            ),
                            linkOgg = "https://vk.com/voice/msg.ogg",
                            linkMp3 = "https://vk.com/voice/msg.mp3"
                        )
                    )
                ))
            )
        )

        val updateResult = WallService.update(updateEntity)

        assertEquals(expected = false, actual = updateResult)
    }

    @Test
    fun positiveAddCommentToPost() {
        val postAdded = WallService.add(
            Post(
                id = 1,
                ownerId = 1,
                createdBy = 1,
                date = 2026_01_01,
                text = "Hello",
                replyOwnerId = 1,
                comments = Comments(3, true, false, true, false),
                copyright = Copyright(1, "link", "name", "type"),
                likes = Likes(4, true, false, true),
                views = View(1000),
                attachments = emptyList()
            )
        )

        val donut = Donut(
            isDone = true,
            placeholder = "Текст заглушки"
        )

        val thread = ThreadQ(
            count = 5,
            items = listOf("item1", "item2")
        )

        val testComment = Comment(
            id = 1,
            fromId = 305,
            date = 1700000000,
            text = "Это тестовый комментарий",
            donut = donut,
            replyToUser = 0,
            replyToComment = 0,
            attachments = listOf(
                AttachmentAudio("audio", Audio(
                    id = 456789012,
                    ownerId = 123456,
                    artist = "Imagine Dragons",
                    title = "Believer",
                    duration = 204,
                    url = "https://cs1-50v4.vkuseraudio.net/something.mp3",
                    lyricsId = 9876543,
                    albumId = 55,
                    genreId = 18,
                    date = 1672531200,
                    noSearch = false,
                    isHq = true
                )),
                AttachmentDocument(type = "document", Document(
                    id = 987123456,
                    ownerId = 123456,
                    title = "Project_Specifications_v2.pdf",
                    size = 2048576,
                    ext = "pdf",
                    url = "https://vk.com/doc123456_987123456",
                    date = 1677648000,
                    type = 1,
                    preview = Preview(
                        photo = Photo(
                            sizes = 604
                        ),
                        graffiti = Graffiti(
                            src = "https://vk.com/graffiti/test.png",
                            width = 400,
                            height = 300
                        ),
                        audioMessage = AudioMessage(
                            duration = 15,
                            waveform = arrayOf(
                                10,
                                25,
                                40,
                                35,
                                20,
                                5,
                                15,
                                30,
                                45,
                                20,
                                5
                            ),
                            linkOgg = "https://vk.com/voice/msg.ogg",
                            linkMp3 = "https://vk.com/voice/msg.mp3"
                        )
                    )
                ))
            ),
            parentsStack = listOf(100, 99),
            thread = thread
        )

        val createComment = WallService.createComment(postAdded.id, testComment)

        assertEquals(expected = testComment, actual = createComment)
    }

    @Test(expected = PostNotFoundException::class)
    fun negativeAddCommentToPost() {
        val postAdded = WallService.add(
            Post(
                id = 111111,
                ownerId = 1,
                createdBy = 1,
                date = 2026_01_01,
                text = "Hello",
                replyOwnerId = 1,
                comments = Comments(3, true, false, true, false),
                copyright = Copyright(1, "link", "name", "type"),
                likes = Likes(4, true, false, true),
                views = View(1000),
                attachments = emptyList()
            )
        )

        val donut = Donut(
            isDone = true,
            placeholder = "Текст заглушки"
        )

        val thread = ThreadQ(
            count = 5,
            items = listOf("item1", "item2")
        )

        val testComment = Comment(
            id = 111,
            fromId = 305,
            date = 1700000000,
            text = "Это тестовый комментарий",
            donut = donut,
            replyToUser = 0,
            replyToComment = 0,
            attachments = listOf(
                AttachmentAudio("audio", Audio(
                    id = 456789012,
                    ownerId = 123456,
                    artist = "Imagine Dragons",
                    title = "Believer",
                    duration = 204,
                    url = "https://cs1-50v4.vkuseraudio.net/something.mp3",
                    lyricsId = 9876543,
                    albumId = 55,
                    genreId = 18,
                    date = 1672531200,
                    noSearch = false,
                    isHq = true
                )),
                AttachmentDocument(type = "document", Document(
                    id = 987123456,
                    ownerId = 123456,
                    title = "Project_Specifications_v2.pdf",
                    size = 2048576,
                    ext = "pdf",
                    url = "https://vk.com/doc123456_987123456",
                    date = 1677648000,
                    type = 1,
                    preview = Preview(
                        photo = Photo(
                            sizes = 604
                        ),
                        graffiti = Graffiti(
                            src = "https://vk.com/graffiti/test.png",
                            width = 400,
                            height = 300
                        ),
                        audioMessage = AudioMessage(
                            duration = 15,
                            waveform = arrayOf(
                                10,
                                25,
                                40,
                                35,
                                20,
                                5,
                                15,
                                30,
                                45,
                                20,
                                5
                            ),
                            linkOgg = "https://vk.com/voice/msg.ogg",
                            linkMp3 = "https://vk.com/voice/msg.mp3"
                        )
                    )
                ))
            ),
            parentsStack = listOf(100, 99),
            thread = thread
        )

        WallService.createComment(333, testComment)
    }

    @After
    fun clearDataAfterEachTest() {
        WallService.clear()
    }
}