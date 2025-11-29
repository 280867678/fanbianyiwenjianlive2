package c.a.c.a.a.d;

import c.a.c.a.a.a.c;
import c.a.c.a.a.e.g.a;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private File f2659a;

    /* renamed from: b  reason: collision with root package name */
    private a f2660b;

    public b(String str, a aVar) {
        this.f2659a = null;
        this.f2660b = null;
        this.f2659a = new File(str);
        this.f2660b = aVar;
    }

    private static String a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "id");
            jSONObject.put(IjkMediaPlayer.f.m, str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        if (this.f2659a != null) {
            if (this.f2659a.exists() && this.f2659a.isDirectory() && this.f2659a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f2659a.list()) {
                    arrayList.add(str);
                }
                Collections.sort(arrayList);
                String str2 = (String) arrayList.get(arrayList.size() - 1);
                int size = arrayList.size();
                if (str2.equals(new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log")) {
                    if (arrayList.size() >= 2) {
                        str2 = (String) arrayList.get(arrayList.size() - 2);
                        size--;
                    } else {
                        return;
                    }
                }
                if (!this.f2660b.a(a(c.a(this.f2659a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i = 0; i < size; i++) {
                    new File(this.f2659a, (String) arrayList.get(i)).delete();
                }
            }
        }
    }

    public final void a() {
        new Thread(new c(this)).start();
    }
}
