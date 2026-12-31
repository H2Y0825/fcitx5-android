/*
 * SPDX-License-Identifier: LGPL-2.1-or-later
 */
package org.fcitx.fcitx5.android.input.keyboard

import android.annotation.SuppressLint
import android.content.Context
import org.fcitx.fcitx5.android.R
import org.fcitx.fcitx5.android.core.InputMethodEntry
import org.fcitx.fcitx5.android.data.theme.Theme
import splitties.views.imageResource

/** 顯示注音，實際送出大千鍵位的字元 */
private class ZhuyinKey(label: String, char: String) : KeyDef(
    Appearance.Text(displayText = label, textSize = 20f, percentWidth = 1f / 11),
    setOf(Behavior.Press(KeyAction.FcitxKeyAction(char))),
    arrayOf(Popup.Preview(label))
)

private fun row(labels: String, chars: String): List<KeyDef> =
    labels.indices.map { ZhuyinKey(labels[it].toString(), chars[it].toString()) }

@SuppressLint("ViewConstructor")
class ZhuyinKeyboard(context: Context, theme: Theme) : BaseKeyboard(context, theme, Layout) {

    companion object {
        const val Name = "Zhuyin"

        val Layout: List<List<KeyDef>> = listOf(
            row("ㄅㄉˇˋㄓˊ˙ㄚㄞㄢㄦ", "1234567890-"),
            row("ㄆㄊㄍㄐㄔㄗㄧㄛㄟㄣ", "qwertyuiop"),
            row("ㄇㄋㄎㄑㄕㄘㄨㄜㄠㄤ", "asdfghjkl;"),
            row("ㄈㄌㄏㄒㄖㄙㄩㄝㄡㄥ", "zxcvbnm,./"),
            listOf(
                LayoutSwitchKey("?123", ""),
                LanguageKey(),
                SpaceKey(),
                BackspaceKey(),
                ReturnKey()
            )
        )
    }

    private val space: TextKeyView by lazy { findViewById(R.id.button_space) }
    private val returnKey: ImageKeyView by lazy { findViewById(R.id.button_return) }

    override fun onReturnDrawableUpdate(returnDrawable: Int) {
        returnKey.img.imageResource = returnDrawable
    }

    override fun onInputMethodUpdate(ime: InputMethodEntry) {
        space.mainText.text = ime.displayName
    }
}
