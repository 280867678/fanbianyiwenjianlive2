package com.google.android.exoplayer2.text.p178e;

import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.text.e.a */
/* loaded from: classes.dex */
public final class SubripDecoder extends SimpleSubtitleDecoder {

    /* renamed from: a */
    private static final String f17323a = "SubripDecoder";

    /* renamed from: b */
    private static final String f17324b = "(?:(\\d+):)?(\\d+):(\\d+),(\\d+)";

    /* renamed from: c */
    private static final Pattern f17325c = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))?\\s*");

    /* renamed from: d */
    private final StringBuilder f17326d = new StringBuilder();

    public SubripDecoder() {
        super(f17323a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public SubripSubtitle mo21028a(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        LongArray lVar = new LongArray();
        ParsableByteArray qVar = new ParsableByteArray(bArr, i);
        while (true) {
            String E = qVar.m20202E();
            if (E == null) {
                break;
            } else if (E.length() != 0) {
                try {
                    Integer.parseInt(E);
                    String E2 = qVar.m20202E();
                    if (E2 == null) {
                        Log.w(f17323a, "Unexpected end");
                        break;
                    }
                    Matcher matcher = f17325c.matcher(E2);
                    if (matcher.matches()) {
                        boolean z2 = true;
                        lVar.m20251a(m21185a(matcher, 1));
                        if (!TextUtils.isEmpty(matcher.group(6))) {
                            lVar.m20251a(m21185a(matcher, 6));
                        } else {
                            z2 = false;
                        }
                        this.f17326d.setLength(0);
                        while (true) {
                            String E3 = qVar.m20202E();
                            if (TextUtils.isEmpty(E3)) {
                                break;
                            }
                            if (this.f17326d.length() > 0) {
                                this.f17326d.append("<br>");
                            }
                            this.f17326d.append(E3.trim());
                        }
                        arrayList.add(new Cue(Html.fromHtml(this.f17326d.toString())));
                        if (z2) {
                            arrayList.add(null);
                        }
                    } else {
                        Log.w(f17323a, "Skipping invalid timing: " + E2);
                    }
                } catch (NumberFormatException unused) {
                    Log.w(f17323a, "Skipping invalid index: " + E);
                }
            }
        }
        Cue[] cueArr = new Cue[arrayList.size()];
        arrayList.toArray(cueArr);
        return new SubripSubtitle(cueArr, lVar.m20250b());
    }

    /* renamed from: a */
    private static long m21185a(Matcher matcher, int i) {
        return ((Long.parseLong(matcher.group(i + 1)) * 60 * 60 * 1000) + (Long.parseLong(matcher.group(i + 2)) * 60 * 1000) + (Long.parseLong(matcher.group(i + 3)) * 1000) + Long.parseLong(matcher.group(i + 4))) * 1000;
    }
}
