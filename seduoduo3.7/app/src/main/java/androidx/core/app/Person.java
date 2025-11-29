package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.IconCompat;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* loaded from: classes.dex */
public class Person {
    @Nullable

    /* renamed from: a */
    public CharSequence f3172a;
    @Nullable

    /* renamed from: b */
    public IconCompat f3173b;
    @Nullable

    /* renamed from: c */
    public String f3174c;
    @Nullable

    /* renamed from: d */
    public String f3175d;

    /* renamed from: e */
    public boolean f3176e;

    /* renamed from: f */
    public boolean f3177f;

    /* loaded from: classes.dex */
    public static class Builder {
    }

    @Nullable
    /* renamed from: a */
    public IconCompat m40183a() {
        return this.f3173b;
    }

    @Nullable
    /* renamed from: b */
    public String m40182b() {
        return this.f3175d;
    }

    @Nullable
    /* renamed from: c */
    public CharSequence m40181c() {
        return this.f3172a;
    }

    @Nullable
    /* renamed from: d */
    public String m40180d() {
        return this.f3174c;
    }

    /* renamed from: e */
    public boolean m40179e() {
        return this.f3176e;
    }

    /* renamed from: f */
    public boolean m40178f() {
        return this.f3177f;
    }

    @NonNull
    /* renamed from: g */
    public String m40177g() {
        String str = this.f3174c;
        if (str != null) {
            return str;
        }
        if (this.f3172a == null) {
            return "";
        }
        return "name:" + ((Object) this.f3172a);
    }

    @NonNull
    /* renamed from: h */
    public android.app.Person m40176h() {
        return new Person.Builder().setName(m40181c()).setIcon(m40183a() != null ? m40183a().m39930i() : null).setUri(m40180d()).setKey(m40182b()).setBot(m40179e()).setImportant(m40178f()).build();
    }

    @NonNull
    /* renamed from: i */
    public Bundle m40175i() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence(VUserManagerService.TAG_NAME, this.f3172a);
        IconCompat iconCompat = this.f3173b;
        bundle.putBundle(VUserManagerService.ATTR_ICON_PATH, iconCompat != null ? iconCompat.m39931h() : null);
        bundle.putString("uri", this.f3174c);
        bundle.putString("key", this.f3175d);
        bundle.putBoolean("isBot", this.f3176e);
        bundle.putBoolean("isImportant", this.f3177f);
        return bundle;
    }
}
