package e.c.a.j;

import android.content.Context;
import com.blmvl.blvl.bean.UploadTaskInfo;
import com.blmvl.blvl.bean.UploadVideoTaskBean;
import com.blmvl.blvl.db.UploadVideoTaskBeanDao;
import e.c.a.j.c;
import e.c.a.k.b0;
import e.c.a.k.o;
import e.f.a.d.m0;
import h.a.b.k.f;
import h.a.b.k.h;
import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import me.pzyhe.gdlrup.R;

/* compiled from: UploadManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public Context f8539a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<c> f8540b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    public c.AbstractC0077c f8541c = null;

    /* renamed from: d  reason: collision with root package name */
    public ThreadPoolExecutor f8542d;

    /* renamed from: e  reason: collision with root package name */
    public String f8543e;

    /* renamed from: f  reason: collision with root package name */
    public e.c.a.j.a f8544f;

    /* compiled from: UploadManager.java */
    /* loaded from: classes.dex */
    public class a implements c.AbstractC0077c {
        public a() {
        }

        @Override // e.c.a.j.c.AbstractC0077c
        public void a(long j) {
            int size = b.this.f8540b.size();
            for (int i2 = 0; i2 < size; i2++) {
                c cVar = (c) b.this.f8540b.get(i2);
                if (cVar.c() == j) {
                    b.this.f8540b.remove(cVar);
                    return;
                }
            }
        }
    }

    public b(Context context) {
        this.f8539a = context;
        a(context);
    }

    public void b(long j) {
        int size = this.f8540b.size();
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = this.f8540b.get(i2);
            if (cVar.c() == j) {
                cVar.h();
                return;
            }
        }
    }

    public final void a(Context context) {
        this.f8542d = new ThreadPoolExecutor(5, 5, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(2000));
        this.f8541c = new a();
        this.f8543e = b0.D().i();
        a(context, this.f8543e);
    }

    public void b() {
        int size = this.f8540b.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f8540b.get(i2).j();
        }
    }

    public final void a(Context context, String str) {
        try {
            b();
            this.f8540b = new ArrayList<>();
            f<UploadVideoTaskBean> f2 = o.a().f();
            f2.a(UploadVideoTaskBeanDao.Properties.UserId.a(str), new h[0]);
            ArrayList arrayList = (ArrayList) f2.a().b();
            if (arrayList != null && arrayList.size() > 0) {
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    c cVar = new c(context, (UploadVideoTaskBean) arrayList.get(i2), this.f8542d, str, false);
                    cVar.a(this.f8541c);
                    cVar.a("public", this.f8544f);
                    this.f8540b.add(cVar);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(UploadVideoTaskBean uploadVideoTaskBean) {
        try {
            c cVar = new c(this.f8539a, uploadVideoTaskBean, this.f8542d, this.f8543e, true);
            cVar.a(this.f8541c);
            cVar.a("public", this.f8544f);
            cVar.h();
            this.f8540b.add(cVar);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public ArrayList<UploadTaskInfo> a() {
        ArrayList<UploadTaskInfo> arrayList = new ArrayList<>();
        int size = this.f8540b.size();
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = this.f8540b.get(i2);
            UploadVideoTaskBean d2 = cVar.d();
            UploadTaskInfo uploadTaskInfo = new UploadTaskInfo();
            uploadTaskInfo.setTaskId(d2.getTaskId());
            uploadTaskInfo.setLocalCoverUrl(d2.getLocalCoverUrl());
            uploadTaskInfo.setLocalVideoUrl(d2.getLocalVideoUrl());
            uploadTaskInfo.setTitle(d2.getTitle());
            uploadTaskInfo.setTags(d2.getTags());
            uploadTaskInfo.setVideoPrice(d2.getVideoPrice());
            uploadTaskInfo.setAddTime(d2.getAddTime());
            uploadTaskInfo.setProgress(d2.getProgress());
            uploadTaskInfo.setDuration(d2.getDuration());
            uploadTaskInfo.setOnUpload(cVar.e());
            arrayList.add(uploadTaskInfo);
        }
        return arrayList;
    }

    public void a(long j) {
        int size = this.f8540b.size();
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = this.f8540b.get(i2);
            if (cVar.c() == j) {
                cVar.j();
                cVar.a();
                this.f8540b.remove(cVar);
                Context context = this.f8539a;
                m0.c(context, context.getResources().getString(R.string.str_task_cancelled));
                return;
            }
        }
    }

    public void a(e.c.a.j.a aVar) {
        this.f8544f = aVar;
        int size = this.f8540b.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f8540b.get(i2).a("public", aVar);
        }
    }
}
