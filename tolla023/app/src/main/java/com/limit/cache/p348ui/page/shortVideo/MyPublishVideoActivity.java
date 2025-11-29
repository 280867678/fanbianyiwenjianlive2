package com.limit.cache.p348ui.page.shortVideo;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.ApplicationC3387b;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.ShortVideoBean;
import com.basics.frame.bean.UserAvatar;
import com.basics.frame.bean.VideoLocalBean;
import com.basics.frame.dialog.DialogC3392b;
import com.basics.frame.widget.DialogC3413j;
import com.blankj.utilcode.util.C3476p;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.load.p285q.p286d.C3852i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.gyf.immersionbar.C5160h;
import com.limit.cache.R$id;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p346h.C5662g0;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.page.shortVideo.MyPublishVideoActivity;
import com.limit.shortvideo.common.MyShortVideoAdapter;
import com.limit.shortvideo.p352dc.ActionStatus;
import com.limit.shortvideo.p352dc.MyShortVideoBean;
import com.limit.shortvideo.p352dc.MyShortVideoData;
import com.limit.shortvideo.p352dc.UpLoadConfig;
import com.limit.shortvideo.p352dc.UpLoadLimit;
import com.limit.shortvideo.p352dc.UpLoadVideoResult;
import com.limit.shortvideo.p352dc.UpdateCover;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import com.umeng.analytics.pro.C6817am;
import com.yalantis.ucrop.C7186i;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1484o;
import p063c.p089d.p090a.p093l.C1488r;
import p063c.p089d.p090a.p093l.C1491u;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1494x;
import p063c.p221k.p222a.C3128b;
import p063c.p221k.p222a.p223a.C3125a;
import p063c.p221k.p222a.p224l.AbstractC3139b;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.C3182c;
import p063c.p244l.p245a.p247f.p248a.C3188d;
import p426f.C7484o;
import p426f.p429c0.C7464p;
import p426f.p430s.C7512l;
import p426f.p430s.C7520t;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7656d0;
import p451h.C7924y;
import p451h.C7926z;

/* renamed from: com.limit.cache.ui.page.shortVideo.MyPublishVideoActivity */
/* loaded from: classes.dex */
public final class MyPublishVideoActivity extends BaseActivity implements BaseQuickAdapter.OnItemChildClickListener {

    /* renamed from: u */
    public static final C6344a f24955u = new C6344a(null);

    /* renamed from: v */
    private static String f24956v = "ShortVideoPublishActivity";

    /* renamed from: w */
    private static final String f24957w;

    /* renamed from: x */
    private static final String f24958x;

    /* renamed from: A */
    private DialogC3413j f24959A;

    /* renamed from: B */
    private DialogC3392b f24960B;

    /* renamed from: C */
    private C3188d f24961C;

    /* renamed from: D */
    private MyShortVideoAdapter f24962D;

    /* renamed from: y */
    private String f24963y = "";

    /* renamed from: z */
    private boolean f24964z;

    /* renamed from: com.limit.cache.ui.page.shortVideo.MyPublishVideoActivity$a */
    /* loaded from: classes.dex */
    public static final class C6344a {
        private C6344a() {
        }

        public /* synthetic */ C6344a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.MyPublishVideoActivity$b */
    /* loaded from: classes.dex */
    public static final class C6345b implements C3476p.AbstractC3478b {

        /* renamed from: a */
        final /* synthetic */ int f24965a;

        /* renamed from: b */
        final /* synthetic */ MyPublishVideoActivity f24966b;

        /* renamed from: com.limit.cache.ui.page.shortVideo.MyPublishVideoActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C6346a extends AbstractC3139b {

            /* renamed from: a */
            final /* synthetic */ MyPublishVideoActivity f24967a;

            C6346a(MyPublishVideoActivity myPublishVideoActivity) {
                this.f24967a = myPublishVideoActivity;
            }

            @Override // p063c.p221k.p222a.p224l.AbstractC3139b
            /* renamed from: a */
            public void mo5632a(ArrayList<C3148c> arrayList, boolean z) {
                C7603l.m1980e(arrayList, "photos");
                MyPublishVideoActivity myPublishVideoActivity = this.f24967a;
                String str = arrayList.get(0).f13123c;
                C7603l.m1981d(str, "photos[0].path");
                myPublishVideoActivity.m5781q1(str);
                DialogC3392b dialogC3392b = this.f24967a.f24960B;
                if (dialogC3392b == null) {
                    return;
                }
                dialogC3392b.dismiss();
            }
        }

        /* renamed from: com.limit.cache.ui.page.shortVideo.MyPublishVideoActivity$b$b */
        /* loaded from: classes.dex */
        public static final class C6347b extends AbstractC3139b {

            /* renamed from: a */
            final /* synthetic */ MyPublishVideoActivity f24968a;

            C6347b(MyPublishVideoActivity myPublishVideoActivity) {
                this.f24968a = myPublishVideoActivity;
            }

            @Override // p063c.p221k.p222a.p224l.AbstractC3139b
            /* renamed from: a */
            public void mo5632a(ArrayList<C3148c> arrayList, boolean z) {
                C7603l.m1980e(arrayList, "photos");
                MyPublishVideoActivity myPublishVideoActivity = this.f24968a;
                String str = arrayList.get(0).f13123c;
                C7603l.m1981d(str, "photos[0].path");
                myPublishVideoActivity.m5781q1(str);
                DialogC3392b dialogC3392b = this.f24968a.f24960B;
                if (dialogC3392b == null) {
                    return;
                }
                dialogC3392b.dismiss();
            }
        }

        C6345b(int i, MyPublishVideoActivity myPublishVideoActivity) {
            this.f24965a = i;
            this.f24966b = myPublishVideoActivity;
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: a */
        public void mo5629a(List<String> list) {
            C3125a m16064i;
            AbstractC3139b c6347b;
            C7603l.m1980e(list, "permissionsGranted");
            if (this.f24965a == 0) {
                m16064i = C3128b.m16052b(this.f24966b, true, C1484o.m21662e()).m16063j(1).m16061l(false).m16062k(C7603l.m1974k(this.f24966b.getPackageName(), ".fileProvider")).m16060m(false).m16064i(false);
                c6347b = new C6346a(this.f24966b);
            } else {
                m16064i = C3128b.m16050d(this.f24966b).m16063j(1).m16061l(false).m16062k(C7603l.m1974k(this.f24966b.getPackageName(), ".fileProvider")).m16060m(false).m16064i(false);
                c6347b = new C6347b(this.f24966b);
            }
            m16064i.m16056q(c6347b);
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: b */
        public void mo5628b(List<String> list, List<String> list2) {
            C7603l.m1980e(list, "permissionsDeniedForever");
            C7603l.m1980e(list2, "permissionsDenied");
            C1467b0.m21713e(this.f24966b, "请打开相机和存储权限");
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.MyPublishVideoActivity$c */
    /* loaded from: classes.dex */
    public static final class C6348c extends AbstractC3183d<Object> {

        /* renamed from: e */
        final /* synthetic */ int f24970e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6348c(int i) {
            super(MyPublishVideoActivity.this, true);
            this.f24970e = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            super.mo5613e(str);
            DialogC3413j dialogC3413j = MyPublishVideoActivity.this.f24959A;
            if (dialogC3413j == null) {
                return;
            }
            dialogC3413j.dismiss();
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: g */
        protected void mo5611g(Object obj) {
            MyShortVideoAdapter myShortVideoAdapter;
            C7603l.m1980e(obj, "bean");
            MyShortVideoAdapter myShortVideoAdapter2 = MyPublishVideoActivity.this.f24962D;
            if (myShortVideoAdapter2 != null) {
                myShortVideoAdapter2.remove(this.f24970e);
            }
            DialogC3413j dialogC3413j = MyPublishVideoActivity.this.f24959A;
            if (dialogC3413j != null) {
                dialogC3413j.dismiss();
            }
            MyShortVideoAdapter myShortVideoAdapter3 = MyPublishVideoActivity.this.f24962D;
            List<MyShortVideoData> data = myShortVideoAdapter3 == null ? null : myShortVideoAdapter3.getData();
            if (!(data == null || data.isEmpty()) || (myShortVideoAdapter = MyPublishVideoActivity.this.f24962D) == null) {
                return;
            }
            MyPublishVideoActivity myPublishVideoActivity = MyPublishVideoActivity.this;
            myShortVideoAdapter.setEmptyView(C1478j.m21689e(myPublishVideoActivity, (RecyclerView) myPublishVideoActivity.findViewById(R$id.rvVideos)));
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.MyPublishVideoActivity$d */
    /* loaded from: classes.dex */
    public static final class C6349d extends AbstractC3183d<MyShortVideoBean> {
        C6349d(boolean z) {
            super(MyPublishVideoActivity.this, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            super.mo5613e(str);
            ((SmartRefreshLayout) MyPublishVideoActivity.this.findViewById(R$id.mRefresh)).m5242w();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(MyShortVideoBean myShortVideoBean) {
            C7603l.m1980e(myShortVideoBean, "bean");
            ((SmartRefreshLayout) MyPublishVideoActivity.this.findViewById(R$id.mRefresh)).m5242w();
            C1457d.C1458a c1458a = C1457d.f6844a;
            MyPublishVideoActivity myPublishVideoActivity = MyPublishVideoActivity.this;
            int i = R$id.ivCover;
            ImageView imageView = (ImageView) myPublishVideoActivity.findViewById(i);
            String cover_picture = myShortVideoBean.getCover_picture();
            String str = "";
            if (cover_picture == null) {
                cover_picture = str;
            }
            c1458a.m21745f(imageView, cover_picture);
            ImageView imageView2 = (ImageView) MyPublishVideoActivity.this.findViewById(i);
            String cover_picture2 = myShortVideoBean.getCover_picture();
            if (cover_picture2 != null) {
                str = cover_picture2;
            }
            c1458a.m21748c(imageView2, str, R.drawable.short_video_top_bg, new C3852i());
            List<MyShortVideoData> video = myShortVideoBean.getVideo();
            if (!video.isEmpty()) {
                MyShortVideoAdapter myShortVideoAdapter = MyPublishVideoActivity.this.f24962D;
                if (myShortVideoAdapter == null) {
                    return;
                }
                myShortVideoAdapter.setNewData(video);
                return;
            }
            MyShortVideoAdapter myShortVideoAdapter2 = MyPublishVideoActivity.this.f24962D;
            if (myShortVideoAdapter2 == null) {
                return;
            }
            MyPublishVideoActivity myPublishVideoActivity2 = MyPublishVideoActivity.this;
            myShortVideoAdapter2.setEmptyView(C1478j.m21689e(myPublishVideoActivity2, (RecyclerView) myPublishVideoActivity2.findViewById(R$id.rvVideos)));
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.MyPublishVideoActivity$e */
    /* loaded from: classes.dex */
    public static final class C6350e implements C3188d.AbstractC3189a {

        /* renamed from: b */
        final /* synthetic */ MyShortVideoData f24973b;

        /* renamed from: c */
        final /* synthetic */ int f24974c;

        C6350e(MyShortVideoData myShortVideoData, int i) {
            this.f24973b = myShortVideoData;
            this.f24974c = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public static final void m5771f(MyPublishVideoActivity myPublishVideoActivity, MyShortVideoData myShortVideoData, int i) {
            C7603l.m1980e(myPublishVideoActivity, "this$0");
            C7603l.m1980e(myShortVideoData, "$item");
            myPublishVideoActivity.m5795c1(myShortVideoData, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public static final void m5770g(MyPublishVideoActivity myPublishVideoActivity, MyShortVideoData myShortVideoData) {
            C7603l.m1980e(myPublishVideoActivity, "this$0");
            C7603l.m1980e(myShortVideoData, "$item");
            myPublishVideoActivity.m5780r1(myShortVideoData);
        }

        @Override // p063c.p244l.p245a.p247f.p248a.C3188d.AbstractC3189a
        /* renamed from: a */
        public void mo5776a(int i) {
            MyPublishVideoActivity myPublishVideoActivity;
            int i2;
            MyPublishVideoActivity myPublishVideoActivity2 = MyPublishVideoActivity.this;
            MyPublishVideoActivity myPublishVideoActivity3 = MyPublishVideoActivity.this;
            if (this.f24973b.is_top() == 1) {
                myPublishVideoActivity = MyPublishVideoActivity.this;
                i2 = R.string.cancel_top_sure;
            } else {
                myPublishVideoActivity = MyPublishVideoActivity.this;
                i2 = R.string.top_sure;
            }
            myPublishVideoActivity2.f24959A = new DialogC3413j(myPublishVideoActivity3, myPublishVideoActivity.getString(i2));
            DialogC3413j dialogC3413j = MyPublishVideoActivity.this.f24959A;
            if (dialogC3413j != null) {
                dialogC3413j.show();
            }
            DialogC3413j dialogC3413j2 = MyPublishVideoActivity.this.f24959A;
            if (dialogC3413j2 != null) {
                final MyPublishVideoActivity myPublishVideoActivity4 = MyPublishVideoActivity.this;
                final MyShortVideoData myShortVideoData = this.f24973b;
                dialogC3413j2.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.ui.page.shortVideo.g
                    @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                    /* renamed from: a */
                    public final void mo5478a() {
                        MyPublishVideoActivity.C6350e.m5770g(MyPublishVideoActivity.this, myShortVideoData);
                    }
                });
            }
            C3188d c3188d = MyPublishVideoActivity.this.f24961C;
            if (c3188d == null) {
                return;
            }
            c3188d.dismiss();
        }

        @Override // p063c.p244l.p245a.p247f.p248a.C3188d.AbstractC3189a
        /* renamed from: b */
        public void mo5775b() {
            MyPublishVideoActivity myPublishVideoActivity = MyPublishVideoActivity.this;
            MyPublishVideoActivity myPublishVideoActivity2 = MyPublishVideoActivity.this;
            myPublishVideoActivity.f24959A = new DialogC3413j(myPublishVideoActivity2, myPublishVideoActivity2.getString(R.string.delete_sure));
            DialogC3413j dialogC3413j = MyPublishVideoActivity.this.f24959A;
            if (dialogC3413j != null) {
                dialogC3413j.show();
            }
            DialogC3413j dialogC3413j2 = MyPublishVideoActivity.this.f24959A;
            if (dialogC3413j2 != null) {
                final MyPublishVideoActivity myPublishVideoActivity3 = MyPublishVideoActivity.this;
                final MyShortVideoData myShortVideoData = this.f24973b;
                final int i = this.f24974c;
                dialogC3413j2.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.ui.page.shortVideo.f
                    @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                    /* renamed from: a */
                    public final void mo5478a() {
                        MyPublishVideoActivity.C6350e.m5771f(MyPublishVideoActivity.this, myShortVideoData, i);
                    }
                });
            }
            C3188d c3188d = MyPublishVideoActivity.this.f24961C;
            if (c3188d == null) {
                return;
            }
            c3188d.dismiss();
        }

        @Override // p063c.p244l.p245a.p247f.p248a.C3188d.AbstractC3189a
        /* renamed from: c */
        public void mo5774c() {
            String str;
            Intent intent = new Intent(MyPublishVideoActivity.this, ShortVideoPublishActivity.class);
            if (this.f24973b.getStatus() == 0) {
                str = this.f24973b.getUrl_path();
            } else {
                str = C5479l.f23177a.m8246p() + '/' + ((Object) this.f24973b.getUrl_path());
            }
            intent.putExtra("urlPath", str);
            intent.putExtra("img", this.f24973b.getVideo_img());
            intent.putExtra("title", this.f24973b.getName());
            intent.putExtra("videoTime", Integer.parseInt(this.f24973b.getVideo_time()));
            intent.putExtra("address", this.f24973b.getAddress());
            intent.putExtra("videoId", this.f24973b.getId());
            MyPublishVideoActivity.this.startActivityForResult(intent, 11);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.MyPublishVideoActivity$f */
    /* loaded from: classes.dex */
    public static final class C6351f extends AbstractC3183d<ActionStatus> {

        /* renamed from: d */
        final /* synthetic */ MyShortVideoData f24975d;

        /* renamed from: e */
        final /* synthetic */ MyPublishVideoActivity f24976e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6351f(MyShortVideoData myShortVideoData, MyPublishVideoActivity myPublishVideoActivity) {
            super(myPublishVideoActivity, true);
            this.f24975d = myShortVideoData;
            this.f24976e = myPublishVideoActivity;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            super.mo5613e(str);
            DialogC3413j dialogC3413j = this.f24976e.f24959A;
            if (dialogC3413j == null) {
                return;
            }
            dialogC3413j.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(ActionStatus actionStatus) {
            MyShortVideoData myShortVideoData;
            C7603l.m1980e(actionStatus, "bean");
            int i = 1;
            if (actionStatus.getStatus() == 1) {
                myShortVideoData = this.f24975d;
            } else {
                myShortVideoData = this.f24975d;
                i = 0;
            }
            myShortVideoData.set_top(i);
            MyShortVideoAdapter myShortVideoAdapter = this.f24976e.f24962D;
            if (myShortVideoAdapter != null) {
                myShortVideoAdapter.notifyDataSetChanged();
            }
            C3188d c3188d = this.f24976e.f24961C;
            if (c3188d != null) {
                c3188d.dismiss();
            }
            DialogC3413j dialogC3413j = this.f24976e.f24959A;
            if (dialogC3413j != null) {
                dialogC3413j.dismiss();
            }
            this.f24976e.m5794d1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.MyPublishVideoActivity$g */
    /* loaded from: classes.dex */
    public static final class C6352g extends AbstractC3183d<UpLoadVideoResult> {
        C6352g() {
            super(MyPublishVideoActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            boolean m2270n;
            super.mo5613e(str);
            ToastUtils.m15413r(R.string.upload_fail);
            m2270n = C7464p.m2270n(str, MyPublishVideoActivity.this.getString(R.string.net_work_unavailable), false, 2, null);
            if (m2270n) {
                C5662g0.f23513a.m7671b(MyPublishVideoActivity.this);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(UpLoadVideoResult upLoadVideoResult) {
            C7603l.m1980e(upLoadVideoResult, C6817am.f26898aH);
            MyPublishVideoActivity.this.m5778t1(upLoadVideoResult.getSrc());
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.MyPublishVideoActivity$h */
    /* loaded from: classes.dex */
    public static final class C6353h extends AbstractC3183d<UpdateCover> {
        C6353h() {
            super(MyPublishVideoActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(UpdateCover updateCover) {
            C7603l.m1980e(updateCover, "bean");
            MyPublishVideoActivity myPublishVideoActivity = MyPublishVideoActivity.this;
            C1467b0.m21713e(myPublishVideoActivity, myPublishVideoActivity.getString(R.string.upload_success));
            C1457d.f6844a.m21743h((ImageView) MyPublishVideoActivity.this.findViewById(R$id.ivCover), MyPublishVideoActivity.this.f24963y);
        }
    }

    static {
        String absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath();
        f24957w = absolutePath;
        f24958x = C7603l.m1974k(absolutePath, "/KuMi/camera/");
    }

    /* renamed from: b1 */
    private final void m5796b1(int i) {
        C3476p.m15173x("STORAGE", "CAMERA").m15183n(new C6345b(i, this)).m15171z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c1 */
    public final void m5795c1(MyShortVideoData myShortVideoData, int i) {
        C3182c.m15947d().m15936c(myShortVideoData.getId()).m2583k(C1493w.m21634f(this)).mo2505d(new C6348c(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d1 */
    public final void m5794d1() {
        C3182c.m15947d().m15922q().m2583k(C1493w.m21634f(this)).mo2505d(new C6349d(!this.f24964z));
    }

    /* renamed from: e1 */
    private final File m5793e1() {
        File file = new File(f24958x);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, System.currentTimeMillis() + ".png");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k1 */
    public static final void m5787k1(MyPublishVideoActivity myPublishVideoActivity, View view) {
        C7603l.m1980e(myPublishVideoActivity, "this$0");
        DialogC3392b dialogC3392b = myPublishVideoActivity.f24960B;
        if (dialogC3392b == null) {
            return;
        }
        dialogC3392b.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l1 */
    public static final void m5786l1(MyPublishVideoActivity myPublishVideoActivity, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(myPublishVideoActivity, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        myPublishVideoActivity.f24964z = true;
        myPublishVideoActivity.m5794d1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m1 */
    public static final void m5785m1(MyPublishVideoActivity myPublishVideoActivity, View view) {
        C7603l.m1980e(myPublishVideoActivity, "this$0");
        if (ApplicationC3387b.f13696a.m15534l()) {
            C1491u.m21642b();
        } else {
            myPublishVideoActivity.startActivityForResult(new Intent(myPublishVideoActivity, ShortVideoPublishActivity.class), 11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n1 */
    public static final void m5784n1(MyPublishVideoActivity myPublishVideoActivity, String str) {
        C7603l.m1980e(myPublishVideoActivity, "this$0");
        myPublishVideoActivity.m5796b1(C7603l.m1984a(str, myPublishVideoActivity.getString(R.string.select_album)) ? 0 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o1 */
    public static final void m5783o1(MyPublishVideoActivity myPublishVideoActivity) {
        C7603l.m1980e(myPublishVideoActivity, "this$0");
        myPublishVideoActivity.f24961C = null;
    }

    /* renamed from: p1 */
    private final void m5782p1(UpLoadLimit upLoadLimit) {
        UpLoadConfig uploading_config;
        if (!((upLoadLimit == null || (uploading_config = upLoadLimit.getUploading_config()) == null || uploading_config.getStatus() != 1) ? false : true) || upLoadLimit.is_uploading() != 1) {
            ((TextView) findViewById(R$id.tvPublish)).setVisibility(8);
        } else {
            ((TextView) findViewById(R$id.tvPublish)).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q1 */
    public final void m5781q1(String str) {
        C7186i.m2848c(Uri.fromFile(new File(str)), Uri.fromFile(m5793e1())).m2845f(1.0f, 1.0f).m2847d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r1 */
    public final void m5780r1(MyShortVideoData myShortVideoData) {
        C3182c.m15947d().m15919t(myShortVideoData.getId()).m2583k(C1493w.m21634f(this)).mo2505d(new C6351f(myShortVideoData, this));
    }

    /* renamed from: s1 */
    private final void m5779s1(String str) {
        ArrayList m2104c;
        List m2076J;
        String m2083C;
        HashMap<String, String> hashMap = new HashMap<>();
        String uuid = UUID.randomUUID().toString();
        C7603l.m1981d(uuid, "randomUUID().toString()");
        String m21692b = C1478j.m21692b();
        C7603l.m1981d(m21692b, "time");
        m2104c = C7512l.m2104c(uuid, "ENNISAPI", m21692b);
        m2076J = C7520t.m2076J(m2104c);
        m2083C = C7520t.m2083C(m2076J, "", null, null, 0, null, null, 62, null);
        String m21651d = C1488r.m21651d(C1494x.m21632a(m2083C));
        C7603l.m1981d(m21651d, "encrypt32(shaSign)");
        String upperCase = m21651d.toUpperCase();
        C7603l.m1981d(upperCase, "(this as java.lang.String).toUpperCase()");
        hashMap.put("strings", uuid);
        hashMap.put("time", m21692b);
        hashMap.put("videosign", upperCase);
        C7926z.C7929c.C7930a c7930a = C7926z.C7929c.f31086a;
        AbstractC7656d0.C7657a c7657a = AbstractC7656d0.f30130a;
        File file = new File(str);
        C7924y.C7925a c7925a = C7924y.f31064c;
        C3182c.m15948c().m15932g(hashMap, c7657a.m1743b("imgs", c7925a.m751a("text/plain;charset=utf-8")), c7930a.m736c("file", str, c7657a.m1744a(file, c7925a.m751a("image/" + ((Object) C1465a0.m21726e(str)) + ";charset=utf-8")))).m2583k(C1493w.m21634f(this)).mo2505d(new C6352g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t1 */
    public final void m5778t1(String str) {
        C3182c.m15947d().m15934e(str).m2583k(C1493w.m21634f(this)).mo2505d(new C6353h());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 69) {
            C7603l.m1982c(intent);
            Uri m2849b = C7186i.m2849b(intent);
            String path = m2849b == null ? null : m2849b.getPath();
            C7603l.m1982c(path);
            C7603l.m1981d(path, "resultUri?.path!!");
            this.f24963y = path;
            m5779s1(path);
        } else if (i2 == 96) {
            C1467b0.m21713e(this, "请重新选择图片上传");
        } else if (i != 11 || i2 != -1) {
        } else {
            m5794d1();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_publish_video);
        C5160h.m9301q0(this).m9315j0(false).m9311l0((Toolbar) findViewById(R$id.toolbar)).m9355E();
        this.f24962D = new MyShortVideoAdapter();
        int i = R$id.rvVideos;
        ((RecyclerView) findViewById(i)).setLayoutManager(new LinearLayoutManager(this));
        MyShortVideoAdapter myShortVideoAdapter = this.f24962D;
        if (myShortVideoAdapter != null) {
            myShortVideoAdapter.bindToRecyclerView((RecyclerView) findViewById(i));
        }
        MyShortVideoAdapter myShortVideoAdapter2 = this.f24962D;
        if (myShortVideoAdapter2 != null) {
            myShortVideoAdapter2.setOnItemChildClickListener(this);
        }
        this.f24960B = new DialogC3392b(this, 2);
        ((ImageView) findViewById(R$id.ivCover)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPublishVideoActivity.m5787k1(MyPublishVideoActivity.this, view);
            }
        });
        ((SmartRefreshLayout) findViewById(R$id.mRefresh)).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.page.shortVideo.d
            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                MyPublishVideoActivity.m5786l1(MyPublishVideoActivity.this, abstractC6532f);
            }
        });
        ((TextView) findViewById(R$id.tvPublish)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPublishVideoActivity.m5785m1(MyPublishVideoActivity.this, view);
            }
        });
        DialogC3392b dialogC3392b = this.f24960B;
        if (dialogC3392b != null) {
            dialogC3392b.m15521d(new DialogC3392b.AbstractC3393a() { // from class: com.limit.cache.ui.page.shortVideo.b
                @Override // com.basics.frame.dialog.DialogC3392b.AbstractC3393a
                /* renamed from: a */
                public final void mo5573a(String str) {
                    MyPublishVideoActivity.m5784n1(MyPublishVideoActivity.this, str);
                }
            });
        }
        m5794d1();
        m5782p1(C5662g0.f23513a.m7672a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
        if (r0 == null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        r20 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005d, code lost:
        if (r0 == null) goto L12;
     */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        String str;
        boolean m2274A;
        String str2;
        C7603l.m1980e(view, "view");
        MyShortVideoAdapter myShortVideoAdapter = this.f24962D;
        MyShortVideoData item = myShortVideoAdapter == null ? null : myShortVideoAdapter.getItem(i);
        C7603l.m1982c(item);
        C7603l.m1981d(item, "this.adapter?.getItem(position)!!");
        int id = view.getId();
        if (id == R.id.ivEdit) {
            C3188d c3188d = new C3188d(this, item.is_top(), item.getStatus(), new C6350e(item, i));
            this.f24961C = c3188d;
            c3188d.showAsDropDown(view);
            C3188d c3188d2 = this.f24961C;
            if (c3188d2 == null) {
                return;
            }
            c3188d2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.limit.cache.ui.page.shortVideo.a
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    MyPublishVideoActivity.m5783o1(MyPublishVideoActivity.this);
                }
            });
        } else if (id != R.id.publishImage) {
        } else {
            if (item.getStatus() == 1) {
                str = item.getUrl_path();
            } else {
                if (item.getStatus() == 2) {
                    String url_path = item.getUrl_path();
                    C7603l.m1982c(url_path);
                    m2274A = C7464p.m2274A(url_path, "http", false, 2, null);
                    if (m2274A) {
                        str = item.getUrl_path();
                    }
                }
                str = C3182c.m15946e() + '/' + ((Object) item.getUrl_path());
                str2 = str;
            }
            ArrayList arrayList = new ArrayList();
            String id2 = item.getId();
            String user_id = item.getUser_id();
            String nick_name = item.getNick_name();
            String address = item.getAddress();
            String name = item.getName();
            String video_time = item.getVideo_time();
            String video_img = item.getVideo_img();
            String str3 = video_img == null ? "" : video_img;
            ClickNum clickNum = new ClickNum(item.getLike(), item.getComment());
            String avatar = ApplicationC3387b.f13696a.m15538h().getAvatar();
            C7603l.m1981d(avatar, "appContext.userInfo.avatar");
            arrayList.add(new ShortVideoBean(0, 0, 0, id2, user_id, nick_name, address, "", name, video_time, str3, str2, 0, 0, clickNum, new UserAvatar(avatar), false, item.getStatus() != 1, item.getStatus() != 1, true, 7, null));
            C5677p.m7632n(this, new ShortVideoFragment(), 0, C7484o.m2193a("data", new VideoLocalBean(0, arrayList)), view, 2, null);
        }
    }
}
