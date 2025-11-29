package com.crashlytics.android.core;

import com.amazonaws.services.p092s3.internal.Constants;
import com.tomatolive.library.utils.ConstantUtils;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.C17633q;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* renamed from: com.crashlytics.android.core.an */
/* loaded from: classes2.dex */
class C4203an implements AbstractC4311z {

    /* renamed from: a */
    private final File f12314a;

    /* renamed from: b */
    private final int f12315b;

    /* renamed from: c */
    private C17633q f12316c;

    /* renamed from: com.crashlytics.android.core.an$a */
    /* loaded from: classes2.dex */
    public class C4205a {

        /* renamed from: a */
        public final byte[] f12320a;

        /* renamed from: b */
        public final int f12321b;

        public C4205a(byte[] bArr, int i) {
            this.f12320a = bArr;
            this.f12321b = i;
        }
    }

    public C4203an(File file, int i) {
        this.f12314a = file;
        this.f12315b = i;
    }

    @Override // com.crashlytics.android.core.AbstractC4311z
    /* renamed from: a */
    public void mo56243a(long j, String str) {
        m56555f();
        m56557b(j, str);
    }

    @Override // com.crashlytics.android.core.AbstractC4311z
    /* renamed from: a */
    public C4227e mo56244a() {
        C4205a e = m56556e();
        if (e == null) {
            return null;
        }
        return C4227e.m56479a(e.f12320a, 0, e.f12321b);
    }

    @Override // com.crashlytics.android.core.AbstractC4311z
    /* renamed from: b */
    public byte[] mo56242b() {
        C4205a e = m56556e();
        if (e == null) {
            return null;
        }
        return e.f12320a;
    }

    /* renamed from: e */
    private C4205a m56556e() {
        if (!this.f12314a.exists()) {
            return null;
        }
        m56555f();
        C17633q qVar = this.f12316c;
        if (qVar == null) {
            return null;
        }
        final int[] iArr = {0};
        final byte[] bArr = new byte[qVar.m17791a()];
        try {
            this.f12316c.m17773b(new C17633q.AbstractC17637c() { // from class: com.crashlytics.android.core.an.1
                @Override // io.fabric.sdk.android.services.common.C17633q.AbstractC17637c
                /* renamed from: a */
                public void mo17761a(InputStream inputStream, int i) throws IOException {
                    try {
                        inputStream.read(bArr, iArr[0], i);
                        int[] iArr2 = iArr;
                        iArr2[0] = iArr2[0] + i;
                    } finally {
                        inputStream.close();
                    }
                }
            });
        } catch (IOException e) {
            C17558d.m18063i().mo17992e(C4287m.f12538a, "A problem occurred while reading the Crashlytics log file.", e);
        }
        return new C4205a(bArr, iArr[0]);
    }

    @Override // com.crashlytics.android.core.AbstractC4311z
    /* renamed from: c */
    public void mo56241c() {
        CommonUtils.m17908a(this.f12316c, "There was a problem closing the Crashlytics log file.");
        this.f12316c = null;
    }

    @Override // com.crashlytics.android.core.AbstractC4311z
    /* renamed from: d */
    public void mo56240d() {
        mo56241c();
        this.f12314a.delete();
    }

    /* renamed from: f */
    private void m56555f() {
        if (this.f12316c == null) {
            try {
                this.f12316c = new C17633q(this.f12314a);
            } catch (IOException e) {
                AbstractC17571l i = C17558d.m18063i();
                i.mo17992e(C4287m.f12538a, "Could not open log file: " + this.f12314a, e);
            }
        }
    }

    /* renamed from: b */
    private void m56557b(long j, String str) {
        int i;
        if (this.f12316c != null) {
            if (str == null) {
                str = Constants.f8361n;
            }
            try {
                if (str.length() > this.f12315b / 4) {
                    str = "..." + str.substring(str.length() - i);
                }
                this.f12316c.m17780a(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", ConstantUtils.PLACEHOLDER_STR_ONE).replaceAll("\n", ConstantUtils.PLACEHOLDER_STR_ONE)).getBytes("UTF-8"));
                while (!this.f12316c.m17776b() && this.f12316c.m17791a() > this.f12315b) {
                    this.f12316c.m17765e();
                }
            } catch (IOException e) {
                C17558d.m18063i().mo17992e(C4287m.f12538a, "There was a problem writing to the Crashlytics log.", e);
            }
        }
    }
}
