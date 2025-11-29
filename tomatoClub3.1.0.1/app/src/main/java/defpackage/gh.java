package defpackage;

import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ImagesObservable.java */
/* renamed from: gh  reason: default package */
/* loaded from: classes.dex */
public class gh implements hh {
    private static gh b;
    private List<LocalMedia> a = new ArrayList();

    private gh() {
        new ArrayList();
        new ArrayList();
        new ArrayList();
    }

    public static gh c() {
        if (b == null) {
            synchronized (gh.class) {
                if (b == null) {
                    b = new gh();
                }
            }
        }
        return b;
    }

    public void a(List<LocalMedia> list) {
        this.a = list;
    }

    public List<LocalMedia> b() {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        return this.a;
    }

    public void a() {
        List<LocalMedia> list = this.a;
        if (list != null) {
            list.clear();
        }
    }
}
