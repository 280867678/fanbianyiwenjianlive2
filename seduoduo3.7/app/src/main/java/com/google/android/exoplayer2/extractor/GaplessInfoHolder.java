package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.util.Util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class GaplessInfoHolder {

    /* renamed from: a */
    public static final Pattern f15080a = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: b */
    public int f15081b = -1;

    /* renamed from: c */
    public int f15082c = -1;

    /* renamed from: a */
    public boolean m29317a(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 <= 0 && i3 <= 0) {
            return false;
        }
        this.f15081b = i2;
        this.f15082c = i3;
        return true;
    }

    /* renamed from: a */
    public boolean m29316a(Metadata metadata) {
        for (int i = 0; i < metadata.m28504a(); i++) {
            Metadata.Entry a = metadata.m28503a(i);
            if (a instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a;
                if ("iTunSMPB".equals(commentFrame.f16261c) && m29315a(commentFrame.f16262d)) {
                    return true;
                }
            } else if (a instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) a;
                if ("com.apple.iTunes".equals(internalFrame.f16273b) && "iTunSMPB".equals(internalFrame.f16274c) && m29315a(internalFrame.f16275d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m29315a(String str) {
        Matcher matcher = f15080a.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String group = matcher.group(1);
            Util.m25335a(group);
            int parseInt = Integer.parseInt(group, 16);
            String group2 = matcher.group(2);
            Util.m25335a(group2);
            int parseInt2 = Integer.parseInt(group2, 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f15081b = parseInt;
            this.f15082c = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m29318a() {
        return (this.f15081b == -1 || this.f15082c == -1) ? false : true;
    }
}
