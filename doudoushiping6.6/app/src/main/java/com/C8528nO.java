package com;

import arm.xa;
import arm.y;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: ۢۢۖۢۖۢۢۖۢۖۖۢۢۢۢۖۖۖۖۢۖۖۖۖۖۖۖۢۖۢ */
/* renamed from: com.nO */
/* loaded from: classes6.dex */
public class C8528nO {

    /* renamed from: a */
    public final C12059tB f27520a;

    /* renamed from: j */
    public final y<List<Throwable>> f27529j;

    /* renamed from: h */
    public final C8537nX f27527h = new C8537nX();

    /* renamed from: i */
    public final C8556nq f27528i = new C8556nq();

    /* renamed from: b */
    public final C8044lN f27521b = new C8044lN();

    /* renamed from: c */
    public final C8580oN f27522c = new C8580oN();

    /* renamed from: d */
    public final C11213pJ f27523d = new C11213pJ();

    /* renamed from: e */
    public final C11413qt f27524e = new C11413qt();

    /* renamed from: f */
    public final C8555np f27525f = new C8555np();

    /* renamed from: g */
    public final C8508mv f27526g = new C8508mv();

    public C8528nO() {
        AbstractC7707j a = C2038Z.m68433a();
        this.f27529j = a;
        this.f27520a = new C12059tB(a);
        List asList = Arrays.asList("Gif", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(asList.size());
        arrayList.addAll(asList);
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        this.f27522c.m42103a(arrayList);
    }

    /* renamed from: a */
    public List<ImageHeaderParser> m42198a() {
        List<ImageHeaderParser> a = this.f27526g.m42212a();
        if (!a.isEmpty()) {
            return a;
        }
        throw new C8524nK();
    }

    /* renamed from: a */
    public <Model> List<xa<Model, ?>> m42197a(Model model) {
        C12059tB tBVar = this.f27520a;
        if (tBVar != null) {
            List b = tBVar.m31498b(model.getClass());
            if (!b.isEmpty()) {
                int size = b.size();
                List<xa<Model, ?>> emptyList = Collections.emptyList();
                boolean z = true;
                for (int i = 0; i < size; i++) {
                    AbstractC2020H h = (AbstractC2020H) b.get(i);
                    if (h.m68453a(model)) {
                        if (z) {
                            emptyList = new ArrayList<>(size - i);
                            z = false;
                        }
                        emptyList.add(h);
                    }
                }
                if (!emptyList.isEmpty()) {
                    return emptyList;
                }
                throw new C8525nL(model, b);
            }
            throw new C8525nL(model);
        }
        throw null;
    }
}
