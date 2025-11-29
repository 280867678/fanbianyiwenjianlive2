package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.extractor.i */
/* loaded from: classes.dex */
public final class GaplessInfoHolder {

    /* renamed from: d */
    private static final String f14080d = "com.apple.iTunes";

    /* renamed from: e */
    private static final String f14081e = "iTunSMPB";

    /* renamed from: b */
    public int f14083b = -1;

    /* renamed from: c */
    public int f14084c = -1;

    /* renamed from: a */
    public static final Id3Decoder.AbstractC2235a f14079a = new Id3Decoder.AbstractC2235a() { // from class: com.google.android.exoplayer2.extractor.i.1
        @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.AbstractC2235a
        /* renamed from: a */
        public boolean mo22481a(int i, int i2, int i3, int i4, int i5) {
            return i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2);
        }
    };

    /* renamed from: f */
    private static final Pattern f14082f = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a */
    public boolean m23103a(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 <= 0 && i3 <= 0) {
            return false;
        }
        this.f14083b = i2;
        this.f14084c = i3;
        return true;
    }

    /* renamed from: a */
    public boolean m23102a(Metadata metadata) {
        for (int i = 0; i < metadata.m22542a(); i++) {
            Metadata.Entry a = metadata.m22541a(i);
            if (a instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a;
                if (f14081e.equals(commentFrame.f15440c) && m23101a(commentFrame.f15441d)) {
                    return true;
                }
            } else if (a instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) a;
                if (f14080d.equals(internalFrame.f15449b) && f14081e.equals(internalFrame.f15450c) && m23101a(internalFrame.f15451d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m23101a(String str) {
        Matcher matcher = f14082f.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1), 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f14083b = parseInt;
            this.f14084c = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m23104a() {
        return (this.f14083b == -1 || this.f14084c == -1) ? false : true;
    }
}
