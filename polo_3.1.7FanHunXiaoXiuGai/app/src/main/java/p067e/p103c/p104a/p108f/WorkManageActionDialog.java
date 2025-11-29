package p067e.p103c.p104a.p108f;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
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
import java.util.ArrayList;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p132a.AbsDialog;
import p067e.p130f.p131a.p135d.ToastUtil;
import org1.greenrobot.eventbus.EventBus;

/* renamed from: e.c.a.f.s0 */
/* loaded from: classes.dex */
public class WorkManageActionDialog extends AbsDialog implements BaseListViewAdapter.AbstractC0888a<WorkManageActionBean> {

    /* renamed from: b */
    public VideoBean f12885b;

    /* renamed from: c */
    public int f12886c;

    /* renamed from: d */
    public Dialog f12887d;

    /* renamed from: e */
    public Context f12888e;

    /* compiled from: WorkManageActionDialog.java */
    /* renamed from: e.c.a.f.s0$a */
    /* loaded from: classes.dex */
    public class C4165a extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ int f12889a;

        public C4165a(int i) {
            this.f12889a = i;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(WorkManageActionDialog.this.f12887d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(WorkManageActionDialog.this.f12888e, str);
            }
            DialogUtil.m9459a(WorkManageActionDialog.this.f12887d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(WorkManageActionDialog.this.f12887d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            DialogUtil.m9459a(WorkManageActionDialog.this.f12887d);
            EventBus.m309d().m320a(new VideoShelfEvent(WorkManageActionDialog.this.f12886c, this.f12889a));
        }
    }

    /* compiled from: WorkManageActionDialog.java */
    /* renamed from: e.c.a.f.s0$b */
    /* loaded from: classes.dex */
    public class C4166b extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ int f12891a;

        public C4166b(int i) {
            this.f12891a = i;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(WorkManageActionDialog.this.f12887d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(WorkManageActionDialog.this.f12888e, str);
            }
            DialogUtil.m9459a(WorkManageActionDialog.this.f12887d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(WorkManageActionDialog.this.f12887d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            DialogUtil.m9459a(WorkManageActionDialog.this.f12887d);
            EventBus.m309d().m320a(new VideoShelfEvent(WorkManageActionDialog.this.f12886c, this.f12891a));
        }
    }

    /* compiled from: WorkManageActionDialog.java */
    /* renamed from: e.c.a.f.s0$c */
    /* loaded from: classes.dex */
    public class C4167c extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ int f12893a;

        public C4167c(int i) {
            this.f12893a = i;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(WorkManageActionDialog.this.f12887d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(WorkManageActionDialog.this.f12888e, str);
            }
            DialogUtil.m9459a(WorkManageActionDialog.this.f12887d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(WorkManageActionDialog.this.f12887d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                DialogUtil.m9459a(WorkManageActionDialog.this.f12887d);
                if (!TextUtils.isEmpty(str)) {
                    EventBus.m309d().m320a(new VideoTopEvent(WorkManageActionDialog.this.f12886c, this.f12893a, JSON.parseObject(str).getIntValue("is_top")));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public WorkManageActionDialog(@NonNull Context context, VideoBean videoBean, int i) {
        this(context, R.style.SlideDialog);
        this.f12888e = context;
        this.f12885b = videoBean;
        this.f12886c = i;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: c */
    public int mo9242c() {
        return 80;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_work_manage;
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
    public final void m9820h() {
        int id = this.f12885b.getId();
        DialogUtil.m9457a(this.f12888e, this.f12887d);
        HttpUtil.m9665l(id, new C4166b(id));
    }

    /* renamed from: i */
    public final void m9819i() {
        int id = this.f12885b.getId();
        DialogUtil.m9457a(this.f12888e, this.f12887d);
        HttpUtil.m9662m(id, new C4165a(id));
    }

    /* renamed from: j */
    public final void m9818j() {
        int id = this.f12885b.getId();
        DialogUtil.m9457a(this.f12888e, this.f12887d);
        HttpUtil.m9656o(id, new C4167c(id));
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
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
                if (this.f12885b.getIs_hide() == 1) {
                    WorkManageActionBean workManageActionBean = new WorkManageActionBean();
                    workManageActionBean.setIconType(R.mipmap.ic_action_on_shelf);
                    workManageActionBean.setTitle("上架視頻");
                    workManageActionBean.setDesc("下架的視頻可以再次上架");
                    workManageActionBean.setViewRenderType(3);
                    arrayList.add(workManageActionBean);
                } else {
                    if (this.f12885b.getStatus() == 1) {
                        WorkManageActionBean workManageActionBean2 = new WorkManageActionBean();
                        workManageActionBean2.setIconType(R.mipmap.ic_action_share);
                        workManageActionBean2.setTitle("分享視頻");
                        workManageActionBean2.setViewRenderType(1);
                        workManageActionBean2.setDesc("邀請到新朋友可獲得推廣福利");
                        arrayList.add(workManageActionBean2);
                        if (this.f12885b.getIs_top() == 0) {
                            WorkManageActionBean workManageActionBean3 = new WorkManageActionBean();
                            workManageActionBean3.setIconType(R.mipmap.ic_action_top);
                            workManageActionBean3.setViewRenderType(2);
                            workManageActionBean3.setTitle("置頂視頻");
                            workManageActionBean3.setDesc("最多可在個人主頁置頂3個視頻");
                            arrayList.add(workManageActionBean3);
                        } else if (this.f12885b.getIs_top() == 1) {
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
                this.f12887d = DialogUtil.m9458a(getContext());
                workManageActionAdapter.addItems(arrayList);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        LogUtil.m9410a("BL_DIALOG_WORK_MANAGE_ACTION");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, WorkManageActionBean workManageActionBean, int i) {
        try {
            if (workManageActionBean.getViewRenderType() == 1) {
                if (this.f12885b != null) {
                    DialogUtil.m9457a(this.f12888e, new VideoShareDialog(getContext(), this.f12885b.getTitle(), this.f12885b.getCover_thumb_url()));
                }
            } else if (workManageActionBean.getViewRenderType() == 2) {
                m9818j();
            } else if (workManageActionBean.getViewRenderType() == 3) {
                m9820h();
            } else if (workManageActionBean.getViewRenderType() == 4) {
                m9819i();
            }
            dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public WorkManageActionDialog(@NonNull Context context, int i) {
        super(context, i);
    }
}
