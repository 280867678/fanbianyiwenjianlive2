package tencent.p189fa;

import android.content.Context;
import android.content.SharedPreferences;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: tencent.fa.l */
/* loaded from: classes.dex */
public class HeartBeatInfoStorage {

    /* renamed from: a */
    public final SharedPreferences f9185a;

    public HeartBeatInfoStorage(Context context, String str) {
        this.f9185a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    /* renamed from: a */
    public final synchronized void m8596a() {
        long j = this.f9185a.getLong("fire-count", 0L);
        String str = null;
        String str2 = "";
        for (Map.Entry<String, ?> entry : this.f9185a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str3 : (Set) entry.getValue()) {
                    if (str == null || str.compareTo(str3) > 0) {
                        str2 = entry.getKey();
                        str = str3;
                    }
                }
            }
        }
        HashSet hashSet = new HashSet(this.f9185a.getStringSet(str2, new HashSet()));
        hashSet.remove(str);
        this.f9185a.edit().putStringSet(str2, hashSet).putLong("fire-count", j - 1).commit();
    }

    /* renamed from: b */
    public synchronized void m8595b() {
        SharedPreferences.Editor edit = this.f9185a.edit();
        for (Map.Entry<String, ?> entry : this.f9185a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                edit.remove(entry.getKey());
            }
        }
        edit.remove("fire-count");
        edit.commit();
    }

    /* renamed from: c */
    public synchronized List<HeartBeatResult> m8594c() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : this.f9185a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                arrayList.add(new AutoValue_HeartBeatResult(entry.getKey(), new ArrayList((Set) entry.getValue())));
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            this.f9185a.edit().putLong("fire-global", currentTimeMillis).commit();
        }
        return arrayList;
        return arrayList;
    }

    /* renamed from: d */
    public synchronized void m8593d(long j, String str) {
        String format;
        synchronized (this) {
            format = new Date(j).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        if (!this.f9185a.getString("last-used-date", "").equals(format)) {
            long j2 = this.f9185a.getLong("fire-count", 0L);
            if (j2 + 1 == 30) {
                m8596a();
                j2 = this.f9185a.getLong("fire-count", 0L);
            }
            HashSet hashSet = new HashSet(this.f9185a.getStringSet(str, new HashSet()));
            hashSet.add(format);
            this.f9185a.edit().putStringSet(str, hashSet).putLong("fire-count", j2 + 1).putString("last-used-date", format).commit();
        }
    }
}
