package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.blmvl.blvl.adapter.VideoCollectManageAdapter;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.blmvl.blvl.bean.VideoCollectManageActionBean;
import com.comod.baselib.list.BaseListViewAdapter;
import java.util.ArrayList;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p130f.p131a.p132a.AbsDialog;
import p067e.p130f.p131a.p135d.ToastUtil;

/* renamed from: e.c.a.f.p0 */
/* loaded from: classes.dex */
public class VideoCollectManageActionDialog extends AbsDialog implements BaseListViewAdapter.AbstractC0888a<VideoCollectManageActionBean> {

    /* renamed from: b */
    public VideoCollectInfoBean f12838b;

    /* renamed from: c */
    public AbstractC4155c f12839c;

    /* renamed from: d */
    public RecyclerView f12840d;

    /* compiled from: VideoCollectManageActionDialog.java */
    /* renamed from: e.c.a.f.p0$a */
    /* loaded from: classes.dex */
    public class C4153a extends HttpCallback {
        public C4153a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(VideoCollectManageActionDialog.this.getContext(), str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            if (VideoCollectManageActionDialog.this.f12839c != null) {
                VideoCollectManageActionDialog.this.f12839c.mo9806a(VideoCollectManageActionDialog.this.f12838b);
            }
        }
    }

    /* compiled from: VideoCollectManageActionDialog.java */
    /* renamed from: e.c.a.f.p0$b */
    /* loaded from: classes.dex */
    public class C4154b extends HttpCallback {
        public C4154b() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(VideoCollectManageActionDialog.this.getContext(), str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            if (VideoCollectManageActionDialog.this.f12839c != null) {
                VideoCollectManageActionDialog.this.f12839c.mo9806a(VideoCollectManageActionDialog.this.f12838b);
            }
        }
    }

    /* compiled from: VideoCollectManageActionDialog.java */
    /* renamed from: e.c.a.f.p0$c */
    /* loaded from: classes.dex */
    public interface AbstractC4155c {
        /* renamed from: a */
        void mo9806a(VideoCollectInfoBean videoCollectInfoBean);
    }

    public VideoCollectManageActionDialog(@NonNull Context context, VideoCollectInfoBean videoCollectInfoBean) {
        this(context, (int) R.style.SlideDialog);
        this.f12838b = videoCollectInfoBean;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: c */
    public int mo9242c() {
        return 80;
    }

    /* renamed from: c */
    public final void m9872c(Window window) {
        this.f12840d = (RecyclerView) window.findViewById(R.id.recyclerView);
        this.f12840d.setItemAnimator(new DefaultItemAnimator());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f12840d.setLayoutManager(linearLayoutManager);
        VideoCollectManageAdapter videoCollectManageAdapter = new VideoCollectManageAdapter();
        this.f12840d.setAdapter(videoCollectManageAdapter);
        videoCollectManageAdapter.setOnItemClickListener(this);
        ArrayList arrayList = new ArrayList();
        if (this.f12838b.getIs_top() == 0) {
            VideoCollectManageActionBean videoCollectManageActionBean = new VideoCollectManageActionBean();
            videoCollectManageActionBean.setIconType(R.mipmap.ic_action_top);
            videoCollectManageActionBean.setViewRenderType(1);
            videoCollectManageActionBean.setTitle(getContext().getResources().getString(R.string.str_top_video_collect));
            videoCollectManageActionBean.setDesc(getContext().getString(R.string.str_video_collect_top_hint));
            arrayList.add(videoCollectManageActionBean);
        } else if (this.f12838b.getIs_top() == 1) {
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

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_video_collect_manage_action;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: e */
    public int mo9240e() {
        return -2;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: f */
    public int mo9239f() {
        return -1;
    }

    /* renamed from: h */
    public final void m9871h() {
        VideoCollectInfoBean videoCollectInfoBean = this.f12838b;
        if (videoCollectInfoBean != null) {
            HttpUtil.m9721c(videoCollectInfoBean.getId(), new C4154b());
        }
    }

    /* renamed from: i */
    public final void m9870i() {
        VideoCollectInfoBean videoCollectInfoBean = this.f12838b;
        if (videoCollectInfoBean != null) {
            HttpUtil.m9653p(videoCollectInfoBean.getId(), new C4153a());
        }
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        m9872c(window);
    }

    public VideoCollectManageActionDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, VideoCollectManageActionBean videoCollectManageActionBean, int i) {
        if (videoCollectManageActionBean.getViewRenderType() == 1) {
            m9870i();
        } else if (videoCollectManageActionBean.getViewRenderType() == 2) {
            m9871h();
        }
        dismiss();
    }

    /* renamed from: a */
    public void m9875a(AbstractC4155c cVar) {
        this.f12839c = cVar;
    }
}
