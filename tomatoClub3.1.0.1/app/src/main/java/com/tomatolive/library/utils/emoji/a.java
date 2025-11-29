package com.tomatolive.library.utils.emoji;

import com.tomatolive.library.utils.emoji.EmojiParser;

/* compiled from: lambda */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements EmojiParser.EmojiTransformer {
    public static final /* synthetic */ a a = new a();

    private /* synthetic */ a() {
    }

    @Override // com.tomatolive.library.utils.emoji.EmojiParser.EmojiTransformer
    public final String transform(EmojiParser.UnicodeCandidate unicodeCandidate) {
        return EmojiParser.a(unicodeCandidate);
    }
}
