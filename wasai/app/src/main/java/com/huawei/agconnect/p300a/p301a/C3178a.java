package com.huawei.agconnect.p300a.p301a;

import android.content.Context;
import com.huawei.agconnect.p300a.AbstractC3177a;
import com.huawei.agconnect.p300a.AbstractC3187b;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.InputStream;

/* renamed from: com.huawei.agconnect.a.a.a */
/* loaded from: classes.dex */
public class C3178a extends AbstractC3177a {

    /* renamed from: a */
    private final Context f15245a;

    /* renamed from: b */
    private final String f15246b;

    /* renamed from: c */
    private AbstractC3187b f15247c;

    /* renamed from: d */
    private volatile AbstractC3180b f15248d;

    /* renamed from: e */
    private final Object f15249e = new Object();

    public C3178a(Context context, String str) {
        this.f15245a = context;
        this.f15246b = str;
    }

    /* renamed from: a */
    private static AbstractC3187b m9481a(Context context, final InputStream inputStream) {
        return new AbstractC3187b(context) { // from class: com.huawei.agconnect.a.a.a.1
            @Override // com.huawei.agconnect.p300a.AbstractC3187b
            /* renamed from: a */
            public InputStream mo9457a(Context context2) {
                return inputStream;
            }
        };
    }

    /* renamed from: b */
    private static String m9476b(String str) {
        int i = 0;
        if (str.length() > 0) {
            while (str.charAt(i) == '/') {
                i++;
            }
        }
        return IOUtils.DIR_SEPARATOR_UNIX + str.substring(i);
    }

    @Override // com.huawei.agconnect.p300a.AbstractC3177a
    /* renamed from: a */
    public String mo9478a(String str) {
        return m9477a(str, (String) null);
    }

    /* renamed from: a */
    public String m9477a(String str, String str2) {
        if (str != null) {
            if (this.f15248d == null) {
                synchronized (this.f15249e) {
                    if (this.f15248d == null) {
                        if (this.f15247c != null) {
                            this.f15248d = new C3182d(this.f15247c.m9456b());
                            this.f15247c.m9458a();
                            this.f15247c = null;
                        } else {
                            this.f15248d = new C3185g(this.f15245a, this.f15246b);
                        }
                    }
                }
            }
            return this.f15248d.mo9464a(m9476b(str), str2);
        }
        throw new NullPointerException("path must not be null.");
    }

    /* renamed from: a */
    public void m9480a(AbstractC3187b bVar) {
        this.f15247c = bVar;
    }

    @Override // com.huawei.agconnect.p300a.AbstractC3177a
    /* renamed from: a */
    public void mo9479a(InputStream inputStream) {
        m9480a(m9481a(this.f15245a, inputStream));
    }
}
