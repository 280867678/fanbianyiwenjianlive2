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
    private static final String f16106d = "com.apple.iTunes";

    /* renamed from: e */
    private static final String f16107e = "iTunSMPB";

    /* renamed from: b */
    public int f16109b = -1;

    /* renamed from: c */
    public int f16110c = -1;

    /* renamed from: a */
    public static final Id3Decoder.AbstractC2597a f16105a = new Id3Decoder.AbstractC2597a() { // from class: com.google.android.exoplayer2.extractor.i.1
        @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.AbstractC2597a
        /* renamed from: a */
        public boolean mo25066a(int i, int i2, int i3, int i4, int i5) {
            return i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2);
        }
    };

    /* renamed from: f */
    private static final Pattern f16108f = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a */
    public boolean m25688a(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 <= 0 && i3 <= 0) {
            return false;
        }
        this.f16109b = i2;
        this.f16110c = i3;
        return true;
    }

    /* renamed from: a */
    public boolean m25687a(Metadata metadata) {
        for (int i = 0; i < metadata.m25127a(); i++) {
            Metadata.Entry a = metadata.m25126a(i);
            if (a instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a;
                if (f16107e.equals(commentFrame.f17466c) && m25686a(commentFrame.f17467d)) {
                    return true;
                }
            } else if (a instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) a;
                if (f16106d.equals(internalFrame.f17475b) && f16107e.equals(internalFrame.f17476c) && m25686a(internalFrame.f17477d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m25686a(String str) {
        Matcher matcher = f16108f.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1), 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f16109b = parseInt;
            this.f16110c = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m25689a() {
        return (this.f16109b == -1 || this.f16110c == -1) ? false : true;
    }
}
