package defpackage;

import com.one.tomato.thirdpart.m3u8.download.entity.M3U8Task;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DownloadQueue.java */
/* renamed from: al  reason: default package */
/* loaded from: classes.dex */
public class al {
    private List<M3U8Task> a = new ArrayList();

    public boolean a(M3U8Task m3U8Task) {
        return this.a.contains(m3U8Task);
    }

    public boolean b() {
        return e() == 0;
    }

    public void c(M3U8Task m3U8Task) {
        this.a.add(m3U8Task);
    }

    public M3U8Task d() {
        if (this.a.size() >= 2) {
            this.a.remove(0);
            return this.a.get(0);
        } else if (this.a.size() != 1) {
            return null;
        } else {
            this.a.remove(0);
            return null;
        }
    }

    public int e() {
        return this.a.size();
    }

    public M3U8Task a(String str) {
        M3U8Task m3U8Task = new M3U8Task(str);
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i).equals(m3U8Task)) {
                return this.a.get(i);
            }
        }
        return null;
    }

    public boolean b(M3U8Task m3U8Task) {
        return m3U8Task.equals(c());
    }

    public M3U8Task c() {
        if (this.a.size() >= 1) {
            return this.a.get(0);
        }
        return null;
    }

    public void a() {
        this.a.clear();
    }

    public boolean d(M3U8Task m3U8Task) {
        if (a(m3U8Task)) {
            return this.a.remove(m3U8Task);
        }
        return false;
    }
}
