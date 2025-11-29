package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.C6287a;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.extractor.i */
/* loaded from: classes4.dex */
public final class C6194i {

    /* renamed from: d */
    private static final String f18943d = "com.apple.iTunes";

    /* renamed from: e */
    private static final String f18944e = "iTunSMPB";

    /* renamed from: b */
    public int f18946b = -1;

    /* renamed from: c */
    public int f18947c = -1;

    /* renamed from: a */
    public static final C6287a.AbstractC6289a f18942a = new C6287a.AbstractC6289a() { // from class: com.google.android.exoplayer2.extractor.i.1
        @Override // com.google.android.exoplayer2.metadata.id3.C6287a.AbstractC6289a
        /* renamed from: a */
        public boolean mo49882a(int i, int i2, int i3, int i4, int i5) {
            return i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2);
        }
    };

    /* renamed from: f */
    private static final Pattern f18945f = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a */
    public boolean m50290a(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 <= 0 && i3 <= 0) {
            return false;
        }
        this.f18946b = i2;
        this.f18947c = i3;
        return true;
    }

    /* renamed from: a */
    public boolean m50289a(Metadata metadata) {
        for (int i = 0; i < metadata.m49943a(); i++) {
            Metadata.Entry a = metadata.m49942a(i);
            if (a instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a;
                if (f18944e.equals(commentFrame.f19593c) && m50288a(commentFrame.f19594d)) {
                    return true;
                }
            } else if (a instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) a;
                if (f18943d.equals(internalFrame.f19602b) && f18944e.equals(internalFrame.f19603c) && m50288a(internalFrame.f19604d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m50288a(String str) {
        Matcher matcher = f18945f.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1), 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f18946b = parseInt;
            this.f18947c = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m50291a() {
        return (this.f18946b == -1 || this.f18947c == -1) ? false : true;
    }
}
