package com.amap.api.p213a.p214a;

import android.content.Context;
import android.opengl.GLES20;
import com.amap.api.maps.model.GL3DModel;
import com.amap.api.maps.model.GL3DModelOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.amap.api.a.a.lh */
/* loaded from: classes.dex */
public class Gl3dModelManager {

    /* renamed from: b */
    private Context f10749b;

    /* renamed from: c */
    private IAMapDelegate f10750c;

    /* renamed from: a */
    private long f10748a = 0;

    /* renamed from: d */
    private List<Gl3DModelImp> f10751d = new ArrayList();

    /* renamed from: e */
    private List<Integer> f10752e = new ArrayList();

    public Gl3dModelManager(Context context, IAMapDelegate lmVar) {
        this.f10749b = context;
        this.f10750c = lmVar;
    }

    /* renamed from: a */
    public GL3DModel m14020a(GL3DModelOptions gL3DModelOptions) {
        GL3DModel gL3DModel;
        if (gL3DModelOptions == null) {
            return null;
        }
        Gl3DModelImp bzVar = new Gl3DModelImp(this, gL3DModelOptions, this.f10750c);
        StringBuilder sb = new StringBuilder();
        sb.append("model_");
        long j = this.f10748a;
        this.f10748a = 1 + j;
        sb.append(j);
        bzVar.m15909a(sb.toString());
        synchronized (this.f10751d) {
            this.f10751d.add(bzVar);
            gL3DModel = new GL3DModel(bzVar);
        }
        return gL3DModel;
    }

    /* renamed from: a */
    public void m14022a() {
        for (Gl3DModelImp bzVar : this.f10751d) {
            if (bzVar.isVisible()) {
                bzVar.m15912a();
            }
        }
    }

    /* renamed from: b */
    public void m14018b() {
        List<Gl3DModelImp> list = this.f10751d;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: c */
    public void m14017c() {
        List<Gl3DModelImp> list = this.f10751d;
        if (list != null) {
            for (Gl3DModelImp bzVar : list) {
                bzVar.destroy();
            }
            this.f10751d.clear();
        }
    }

    /* renamed from: d */
    public void m14016d() {
        List<Integer> list = this.f10752e;
        if (list != null) {
            Iterator<Integer> it2 = list.iterator();
            while (it2.hasNext()) {
                GLES20.glDeleteTextures(1, new int[]{it2.next().intValue()}, 0);
            }
        }
    }

    /* renamed from: a */
    public void m14019a(String str) {
        try {
            if (this.f10751d != null && this.f10751d.size() > 0) {
                Gl3DModelImp bzVar = null;
                for (int i = 0; i < this.f10751d.size(); i++) {
                    bzVar = this.f10751d.get(i);
                    if (str.equals(bzVar.getId())) {
                        break;
                    }
                }
                if (bzVar != null) {
                    this.f10751d.remove(bzVar);
                    bzVar.destroy();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m14021a(int i) {
        this.f10752e.add(Integer.valueOf(i));
    }
}
