package jonathanfinerty.once;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public class PersistedSet {

    /* renamed from: a */
    public SharedPreferences f40153a;

    /* renamed from: b */
    public Set<String> f40154b = new HashSet();

    /* renamed from: c */
    public final AsyncSharedPreferenceLoader f40155c;

    public PersistedSet(Context context, String str) {
        this.f40155c = new AsyncSharedPreferenceLoader(context, PersistedSet.class.getSimpleName() + str);
    }

    /* renamed from: a */
    public final void m4435a() {
        SharedPreferences.Editor edit = this.f40153a.edit();
        if (Build.VERSION.SDK_INT >= 11) {
            edit.putStringSet("PersistedSetValues", this.f40154b);
        } else {
            edit.putString("PersistedSetValues", m4433a(this.f40154b));
        }
        edit.apply();
    }

    /* renamed from: b */
    public final void m4432b() {
        if (this.f40153a == null) {
            this.f40153a = this.f40155c.m4449a();
            if (Build.VERSION.SDK_INT >= 11) {
                this.f40154b = this.f40153a.getStringSet("PersistedSetValues", new HashSet());
            } else {
                this.f40154b = new HashSet(m4434a(this.f40153a.getString("PersistedSetValues", null)));
            }
        }
    }

    /* renamed from: a */
    public final String m4433a(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        String str = "";
        for (String str2 : set) {
            sb.append(str);
            sb.append(str2);
            str = ",";
        }
        return sb.toString();
    }

    /* renamed from: b */
    public void m4431b(String str) {
        m4432b();
        this.f40154b.remove(str);
        m4435a();
    }

    @NonNull
    /* renamed from: a */
    public final Set<String> m4434a(@Nullable String str) {
        if (str == null) {
            return new HashSet();
        }
        return new HashSet(Arrays.asList(str.split(",")));
    }
}
