package jonathanfinerty.once;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public class PersistedMap {

    /* renamed from: a */
    public SharedPreferences f40150a;

    /* renamed from: b */
    public final Map<String, List<Long>> f40151b = new ConcurrentHashMap();

    /* renamed from: c */
    public final AsyncSharedPreferenceLoader f40152c;

    public PersistedMap(Context context, String str) {
        this.f40152c = new AsyncSharedPreferenceLoader(context, PersistedMap.class.getSimpleName() + str);
    }

    /* renamed from: a */
    public final void m4441a() {
        List<Long> list;
        if (this.f40150a == null) {
            this.f40150a = this.f40152c.m4449a();
            for (String str : this.f40150a.getAll().keySet()) {
                try {
                    list = m4436c(this.f40150a.getString(str, null));
                } catch (ClassCastException unused) {
                    list = m4437b(str);
                }
                this.f40151b.put(str, list);
            }
        }
    }

    /* renamed from: b */
    public final List<Long> m4437b(String str) {
        long j = this.f40150a.getLong(str, -1L);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        this.f40150a.edit().putString(str, m4438a(arrayList)).apply();
        return arrayList;
    }

    /* renamed from: c */
    public final List<Long> m4436c(String str) {
        if (str == null || str.isEmpty()) {
            return Collections.emptyList();
        }
        String[] split = str.split(",");
        ArrayList arrayList = new ArrayList(split.length);
        for (String str2 : split) {
            arrayList.add(Long.valueOf(Long.parseLong(str2)));
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: a */
    public List<Long> m4440a(String str) {
        m4441a();
        List<Long> list = this.f40151b.get(str);
        return list == null ? Collections.emptyList() : list;
    }

    /* renamed from: a */
    public void m4439a(String str, long j) {
        m4441a();
        List<Long> list = this.f40151b.get(str);
        if (list == null) {
            list = new ArrayList<>(1);
        }
        list.add(Long.valueOf(j));
        this.f40151b.put(str, list);
        SharedPreferences.Editor edit = this.f40150a.edit();
        edit.putString(str, m4438a(list));
        edit.apply();
    }

    /* renamed from: a */
    public final String m4438a(List<Long> list) {
        StringBuilder sb = new StringBuilder();
        String str = "";
        for (Long l : list) {
            sb.append(str);
            sb.append(l);
            str = ",";
        }
        return sb.toString();
    }
}
