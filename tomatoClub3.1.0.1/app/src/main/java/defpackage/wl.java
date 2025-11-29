package defpackage;

import android.text.TextUtils;
import com.bumptech.glide.load.model.GlideUrl;

/* compiled from: ImageGlideUrl.java */
/* renamed from: wl  reason: default package */
/* loaded from: classes2.dex */
public class wl extends GlideUrl {
    private String a;

    public wl(String str, String str2) {
        super(str + str2);
        this.a = str2;
    }

    @Override // com.bumptech.glide.load.model.GlideUrl
    public String getCacheKey() {
        if (!TextUtils.isEmpty(this.a)) {
            return this.a;
        }
        return System.currentTimeMillis() + "";
    }
}
