package com.example.shz

import com.example.shz.data.repository.ShuziRepository
import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {
    @Test
    fun testChinesFor() {
        assertEquals("一", ShuziRepository.chinesFor(1))
        assertEquals("五", ShuziRepository.chinesFor(5))
        assertEquals("九", ShuziRepository.chinesFor(9))
        assertEquals("十", ShuziRepository.chinesFor(10))
        assertEquals("十一", ShuziRepository.chinesFor(11))
        assertEquals("十九", ShuziRepository.chinesFor(19))
        assertEquals("二十", ShuziRepository.chinesFor(20))
        assertEquals("二十五", ShuziRepository.chinesFor(25))
        assertEquals("九十九", ShuziRepository.chinesFor(99))
    }

    @Test
    fun testPinyinFor() {
        assertEquals("Yī", ShuziRepository.pinyinFor(1))
        assertEquals("Wǔ", ShuziRepository.pinyinFor(5))
        assertEquals("Jiǔ", ShuziRepository.pinyinFor(9))
        assertEquals("Shí", ShuziRepository.pinyinFor(10))
        assertEquals("Shí yī", ShuziRepository.pinyinFor(11))
        assertEquals("Shí jiǔ", ShuziRepository.pinyinFor(19))
        assertEquals("Èr shí", ShuziRepository.pinyinFor(20))
        assertEquals("Èr shí wǔ", ShuziRepository.pinyinFor(25))
        assertEquals("Jiǔ shí jiǔ", ShuziRepository.pinyinFor(99))
    }
}