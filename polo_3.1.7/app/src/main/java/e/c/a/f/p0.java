package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.blmvl.blvl.adapter.VideoCollectManageAdapter;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.blmvl.blvl.bean.VideoCollectManageActionBean;
import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.i.d;
import e.f.a.d.m0;
import java.util.ArrayList;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoCollectManageActionDialog.java */
/* loaded from: classes.dex */
public class p0 extends e.f.a.a.a implements BaseListViewAdapter.a<VideoCollectManageActionBean> {

    /* renamed from: b  reason: collision with root package name */
    public VideoCollectInfoBean f8417b;

    /* renamed from: c  reason: collision with root package name */
    public c f8418c;

    /* renamed from: d  reason: collision with root package name */
    public RecyclerView f8419d;

    /* compiled from: VideoCollectManageActionDialog.java */
    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(p0.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            if (p0.this.f8418c != null) {
                p0.this.f8418c.a(p0.this.f8417b);
            }
        }
    }

    /* compiled from: VideoCollectManageActionDialog.java */
    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {
        public b() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(p0.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            if (p0.this.f8418c != null) {
                p0.this.f8418c.a(p0.this.f8417b);
            }
        }
    }

    /* compiled from: VideoCollectManageActionDialog.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(VideoCollectInfoBean videoCollectInfoBean);
    }

    public p0(@NonNull Context context, VideoCollectInfoBean videoCollectInfoBean) {
        this(context, (int) R.style.SlideDialog);
        this.f8417b = videoCollectInfoBean;
    }

    @Override // e.f.a.a.a
    public int c() {
        return 80;
    }

    public final void c(Window window) {
        this.f8419d = (RecyclerView) window.findViewById(R.id.recyclerView);
        this.f8419d.setItemAnimator(new DefaultItemAnimator());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f8419d.setLayoutManager(linearLayoutManager);
        VideoCollectManageAdapter videoCollectManageAdapter = new VideoCollectManageAdapter();
        this.f8419d.setAdapter(videoCollectManageAdapter);
        videoCollectManageAdapter.setOnItemClickListener(this);
        ArrayList arrayList = new ArrayList();
        if (this.f8417b.getIs_top() == 0) {
            VideoCollectManageActionBean videoCollectManageActionBean = new VideoCollectManageActionBean();
            videoCollectManageActionBean.setIconType(R.mipmap.ic_action_top);
            videoCollectManageActionBean.setViewRenderType(1);
            videoCollectManageActionBean.setTitle(getContext().getResources().getString(R.string.str_top_video_collect));
            videoCollectManageActionBean.setDesc(getContext().getString(R.string.str_video_collect_top_hint));
            arrayList.add(videoCollectManageActionBean);
        } else if (this.f8417b.getIs_top() == 1) {
            VideoCollectManageActionBean videoCollectManageActionBean2 = new VideoCollectManageActionBean();
            videoCollectManageActionBean2.setIconType(R.mipmap.ic_action_unpink);
            videoCollectManageActionBean2.setTitle(getContext().getResources().getString(R.string.str_cancel_top));
            videoCollectManageActionBean2.setViewRenderType(1);
            videoCollectManageActionBean2.setDesc(getContext().getString(R.string.str_video_collect_top_hint));
            arrayList.add(videoCollectManageActionBean2);
        }
        VideoCollectManageActionBean videoCollectManageActionBean3 = new VideoCollectManageActionBean();
        videoCollectManageActionBean3.setIconType(R.mipmap.ic_action_del);
        videoCollectManageActionBean3.setTitle(getContext().getString(R.string.str_del_video_collect));
        videoCollectManageActionBean3.setViewRenderType(2);
        videoCollectManageActionBean3.setDesc(getContext().getString(R.string.str_del_video_collect_hint));
        arrayList.add(videoCollectManageActionBean3);
        videoCollectManageAdapter.addItems(arrayList);
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_video_collect_manage_action;
    }

    @Override // e.f.a.a.a
    public int e() {
        return -2;
    }

    @Override // e.f.a.a.a
    public int f() {
        return -1;
    }

    public final void h() {
        VideoCollectInfoBean videoCollectInfoBean = this.f8417b;
        if (videoCollectInfoBean != null) {
            d.c(videoCollectInfoBean.getId(), new b());
        }
    }

    public final void i() {
        VideoCollectInfoBean videoCollectInfoBean = this.f8417b;
        if (videoCollectInfoBean != null) {
            d.p(videoCollectInfoBean.getId(), new a());
        }
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        c(window);
    }

    public p0(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public void a(View view, VideoCollectManageActionBean videoCollectManageActionBean, int i2) {
        if (videoCollectManageActionBean.getViewRenderType() == 1) {
            i();
        } else if (videoCollectManageActionBean.getViewRenderType() == 2) {
            h();
        }
        dismiss();
    }

    public void a(c cVar) {
        this.f8418c = cVar;
    }
}
