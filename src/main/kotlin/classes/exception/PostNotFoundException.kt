package classes.exception

class PostNotFoundException(override val message: String): RuntimeException(message)