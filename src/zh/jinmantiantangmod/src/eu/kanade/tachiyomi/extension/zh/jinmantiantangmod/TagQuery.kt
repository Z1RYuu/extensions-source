package eu.kanade.tachiyomi.extension.zh.jinmantiantangmod

// "a，b，-c" asks for albums with a and b but without c
internal class TagQuery(val include: List<String>, val exclude: List<String>) {
    fun toApiQuery(): String = include.joinToString(" +") + exclude.joinToString("") { " -$it" }
}

// Null for a query without a separator, which keeps the site's own syntax
internal fun parseTagQuery(query: String): TagQuery? {
    if (query.none { it in TAG_SEPARATORS }) return null
    val (exclude, include) = query.split(*TAG_SEPARATORS)
        .map { it.trim() }
        .partition { it.startsWith('-') || it.startsWith('－') }
    return TagQuery(
        include.map { it.trimStart('+', '＋').trim() }.filter { it.isNotEmpty() }.distinct(),
        exclude.map { it.trimStart('-', '－').trim() }.filter { it.isNotEmpty() }.distinct(),
    )
}

private val TAG_SEPARATORS = charArrayOf(',', '，', '、')
