package e.c.a.f;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoShelfEvent;
import com.blmvl.blvl.bean.VideoTopEvent;
import com.blmvl.blvl.bean.WorkManageActionAdapter;
import com.blmvl.blvl.bean.WorkManageActionBean;
import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.i.d;
import e.c.a.k.p;
import e.c.a.k.v;
import e.f.a.d.m0;
import java.util.ArrayList;
import me.pzyhe.gdlrup.R;

/* compiled from: WorkManageActionDialog.java */
/* loaded from: classes.dex */
public class s0 extends e.f.a.a.a implements BaseListViewAdapter.a<WorkManageActionBean> {

    /* renamed from: b  reason: collision with root package name */
    public VideoBean f8445b;

    /* renamed from: c  reason: collision with root package name */
    public int f8446c;

    /* renamed from: d  reason: collision with root package name */
    public Dialog f8447d;

    /* renamed from: e  reason: collision with root package name */
    public Context f8448e;

    /* compiled from: WorkManageActionDialog.java */
    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f8449a;

        public a(int i2) {
            this.f8449a = i2;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(s0.this.f8447d);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(s0.this.f8448e, str);
            }
            p.a(s0.this.f8447d);
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(s0.this.f8447d);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            p.a(s0.this.f8447d);
            h.a.a.c.d().a(new VideoShelfEvent(s0.this.f8446c, this.f8449a));
        }
    }

    /* compiled from: WorkManageActionDialog.java */
    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f8451a;

        public b(int i2) {
            this.f8451a = i2;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(s0.this.f8447d);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(s0.this.f8448e, str);
            }
            p.a(s0.this.f8447d);
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(s0.this.f8447d);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            p.a(s0.this.f8447d);
            h.a.a.c.d().a(new VideoShelfEvent(s0.this.f8446c, this.f8451a));
        }
    }

    /* compiled from: WorkManageActionDialog.java */
    /* loaded from: classes.dex */
    public class c extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f8453a;

        public c(int i2) {
            this.f8453a = i2;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(s0.this.f8447d);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(s0.this.f8448e, str);
            }
            p.a(s0.this.f8447d);
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(s0.this.f8447d);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                p.a(s0.this.f8447d);
                if (!TextUtils.isEmpty(str)) {
                    h.a.a.c.d().a(new VideoTopEvent(s0.this.f8446c, this.f8453a, JSON.parseObject(str).getIntValue("is_top")));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public s0(@NonNull Context context, VideoBean videoBean, int i2) {
        this(context, R.style.SlideDialog);
        this.f8448e = context;
        this.f8445b = videoBean;
        this.f8446c = i2;
    }

    @Override // e.f.a.a.a
    public int c() {
        return 80;
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_work_manage;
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
        int id = this.f8445b.getId();
        p.a(this.f8448e, this.f8447d);
        d.l(id, new b(id));
    }

    public final void i() {
        int id = this.f8445b.getId();
        p.a(this.f8448e, this.f8447d);
        d.m(id, new a(id));
    }

    public final void j() {
        int id = this.f8445b.getId();
        p.a(this.f8448e, this.f8447d);
        d.o(id, new c(id));
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        if (window != null) {
            try {
                RecyclerView recyclerView = (RecyclerView) window.findViewById(R.id.recyclerView);
                recyclerView.setItemAnimator(new DefaultItemAnimator());
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
                linearLayoutManager.setOrientation(1);
                recyclerView.setLayoutManager(linearLayoutManager);
                WorkManageActionAdapter workManageActionAdapter = new WorkManageActionAdapter();
                recyclerView.setAdapter(workManageActionAdapter);
                workManageActionAdapter.setOnItemClickListener(this);
                ArrayList arrayList = new ArrayList();
                if (this.f8445b.getIs_hide() == 1) {
                    WorkManageActionBean workManageActionBean = new WorkManageActionBean();
                    workManageActionBean.setIconType(R.mipmap.ic_action_on_shelf);
                    workManageActionBean.setTitle("上架視頻");
                    workManageActionBean.setDesc("下架的視頻可以再次上架");
                    workManageActionBean.setViewRenderType(3);
                    arrayList.add(workManageActionBean);
                } else {
                    if (this.f8445b.getStatus() == 1) {
                        WorkManageActionBean workManageActionBean2 = new WorkManageActionBean();
                        workManageActionBean2.setIconType(R.mipmap.ic_action_share);
                        workManageActionBean2.setTitle("分享視頻");
                        workManageActionBean2.setViewRenderType(1);
                        workManageActionBean2.setDesc("邀請到新朋友可獲得推廣福利");
                        arrayList.add(workManageActionBean2);
                        if (this.f8445b.getIs_top() == 0) {
                            WorkManageActionBean workManageActionBean3 = new WorkManageActionBean();
                            workManageActionBean3.setIconType(R.mipmap.ic_action_top);
                            workManageActionBean3.setViewRenderType(2);
                            workManageActionBean3.setTitle("置頂視頻");
                            workManageActionBean3.setDesc("最多可在個人主頁置頂3個視頻");
                            arrayList.add(workManageActionBean3);
                        } else if (this.f8445b.getIs_top() == 1) {
                            WorkManageActionBean workManageActionBean4 = new WorkManageActionBean();
                            workManageActionBean4.setIconType(R.mipmap.ic_action_unpink);
                            workManageActionBean4.setTitle("取消置頂");
                            workManageActionBean4.setViewRenderType(2);
                            workManageActionBean4.setDesc("最多可在個人主頁置頂3個視頻");
                            arrayList.add(workManageActionBean4);
                        }
                    }
                    WorkManageActionBean workManageActionBean5 = new WorkManageActionBean();
                    workManageActionBean5.setIconType(R.mipmap.ic_action_remove_shelf);
                    workManageActionBean5.setTitle("下架視頻");
                    workManageActionBean5.setDesc("下架後隱藏該視頻，但仍可再次上架");
                    workManageActionBean5.setViewRenderType(4);
                    arrayList.add(workManageActionBean5);
                }
                this.f8447d = p.a(getContext());
                workManageActionAdapter.addItems(arrayList);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        v.a("BL_DIALOG_WORK_MANAGE_ACTION");
    }

    public void a(View view, WorkManageActionBean workManageActionBean, int i2) {
        try {
            if (workManageActionBean.getViewRenderType() == 1) {
                if (this.f8445b != null) {
                    p.a(this.f8448e, new r0(getContext(), this.f8445b.getTitle(), this.f8445b.getCover_thumb_url()));
                }
            } else if (workManageActionBean.getViewRenderType() == 2) {
                j();
            } else if (workManageActionBean.getViewRenderType() == 3) {
                h();
            } else if (workManageActionBean.getViewRenderType() == 4) {
                i();
            }
            dismiss();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public s0(@NonNull Context context, int i2) {
        super(context, i2);
    }
}
