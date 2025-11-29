package com.one.cucumber.p292ui.mine;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.IBinder;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.Fragment;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.entity.UploadInfo;
import com.one.cucumber.entity.event.VideoUploadEvent;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p282e.p283a.C8939e;
import com.one.cucumber.p282e.p284b.C8945d;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UploadService;
import com.one.cucumber.p292ui.mine.UploadVideoActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10722v;
import com.one.cucumber.utils.C10724x;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.tomatolive.library.utils.ConstantUtils;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.mine.UploadVideoActivity */
/* loaded from: classes4.dex */
public class UploadVideoActivity extends BackBaseActivity implements ServiceConnection, BaseQuickAdapter.OnItemClickListener {

    /* renamed from: d */
    private static String f33329d = "key_upload_video";

    /* renamed from: e */
    private RecyclerView f33330e;

    /* renamed from: f */
    private SmartRefreshLayout f33331f;

    /* renamed from: g */
    private BaseQuickAdapter<UploadInfo, BaseViewHolder> f33332g;

    /* renamed from: h */
    private ArrayList<UploadInfo> f33333h;

    /* renamed from: i */
    private ArrayList<C9929a> f33334i;

    /* renamed from: j */
    private UploadService.BinderC9926c f33335j;

    /* renamed from: k */
    private Gloading.Holder f33336k;

    /* renamed from: l */
    private UploadInfo f33337l;

    /* renamed from: m */
    private LinearLayout f33338m;

    /* renamed from: n */
    private TextView f33339n;

    /* renamed from: o */
    private TextView f33340o;

    /* renamed from: p */
    private TextView f33341p;

    /* renamed from: q */
    private boolean f33342q;

    /* renamed from: r */
    private boolean f33343r;

    /* renamed from: a */
    public static void m38752a(Context context, UploadInfo uploadInfo) {
        Intent intent = new Intent(context, UploadVideoActivity.class);
        intent.putExtra(f33329d, uploadInfo);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        m41543a(true);
        this.f28754c.setText(C8607R.string.txt_edit);
        this.f33336k = Gloading.inject(this.f33331f);
        this.f33337l = (UploadInfo) getIntent().getSerializableExtra(f33329d);
        m38747c();
        this.f33331f.mo33353f(false);
        this.f33331f.mo33368b(false);
        this.f33331f.mo33364c(false);
        this.f33331f.mo33336l(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.UploadVideoActivity$1 */
    /* loaded from: classes4.dex */
    public class C99281 extends BaseQuickAdapter<UploadInfo, BaseViewHolder> {
        C99281(int i, List list) {
            super(i, list);
        }

        /* renamed from: a */
        public void onBindViewHolder(@AbstractC0208af BaseViewHolder baseViewHolder, int i, @AbstractC0208af List<Object> list) {
            super.onBindViewHolder(baseViewHolder, i, list);
            if (list.isEmpty()) {
                onBindViewHolder((C99281) baseViewHolder, i);
                return;
            }
            UploadInfo uploadInfo = (UploadInfo) UploadVideoActivity.this.f33333h.get(i);
            int status = uploadInfo.getStatus();
            boolean z = true;
            if (status == 1) {
                baseViewHolder.setText(C8607R.C8610id.tv_status, C8607R.string.uploading);
            } else if (status == 2) {
                baseViewHolder.setText(C8607R.C8610id.tv_status, C8607R.string.stopping);
            } else if (status == 3) {
                baseViewHolder.setText(C8607R.C8610id.tv_status, C8607R.string.upload_fail);
            } else if (status == 4) {
                baseViewHolder.setText(C8607R.C8610id.tv_status, C8607R.string.waiting_upload);
            }
            float currentProgress = uploadInfo.getCurrentProgress();
            baseViewHolder.setProgress(C8607R.C8610id.progressBar, (int) currentProgress);
            int i2 = C8607R.C8610id.tv_progress;
            baseViewHolder.setText(i2, C10724x.m35998a(Double.valueOf(currentProgress)) + "%");
            int i3 = C8607R.C8610id.tv_progress;
            if (uploadInfo.getStatus() != 1) {
                z = false;
            }
            baseViewHolder.setVisible(i3, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(final BaseViewHolder baseViewHolder, UploadInfo uploadInfo) {
            baseViewHolder.getView(C8607R.C8610id.iv_edit).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$UploadVideoActivity$1$wlgsRzQP256MOTIxBajrCeqDTqc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UploadVideoActivity.C99281.this.m38742a(baseViewHolder, view);
                }
            });
            baseViewHolder.setText(C8607R.C8610id.tv_title, TextUtils.isEmpty(uploadInfo.getTitle()) ? uploadInfo.getInfo() : uploadInfo.getTitle());
            int i = C8607R.C8610id.tv_time;
            baseViewHolder.setText(i, C10724x.m35985e(uploadInfo.getTime() + ""));
            boolean z = false;
            baseViewHolder.setVisible(C8607R.C8610id.tv_time, uploadInfo.getUploadType() == 23501);
            baseViewHolder.setGone(C8607R.C8610id.cb_check, ((C9929a) UploadVideoActivity.this.f33334i.get(baseViewHolder.getAdapterPosition())).m38739a());
            baseViewHolder.setVisible(C8607R.C8610id.tv_gif, uploadInfo.getUploadType() == 23502);
            baseViewHolder.setChecked(C8607R.C8610id.cb_check, ((C9929a) UploadVideoActivity.this.f33334i.get(baseViewHolder.getAdapterPosition())).m38737b());
            baseViewHolder.setVisible(C8607R.C8610id.tv_pic_count, uploadInfo.getUploadType() == 23503);
            if (uploadInfo.getUploadType() == 23503) {
                int i2 = C8607R.C8610id.tv_pic_count;
                baseViewHolder.setText(i2, "" + uploadInfo.getSplitFileInfo().getBlockCount());
            }
            String coverVertical = uploadInfo.getSplitFileInfo().getCoverVertical();
            String coverHorizontal = uploadInfo.getSplitFileInfo().getCoverHorizontal();
            if (!TextUtils.isEmpty(coverVertical) || !TextUtils.isEmpty(coverHorizontal)) {
                if (TextUtils.isEmpty(coverVertical)) {
                    coverVertical = coverHorizontal;
                }
                baseViewHolder.setImageBitmap(C8607R.C8610id.iv_cover, BitmapFactory.decodeFile(coverVertical));
            }
            baseViewHolder.setOnCheckedChangeListener(C8607R.C8610id.cb_check, new CompoundButton.OnCheckedChangeListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$UploadVideoActivity$1$_WUVGtrgHHJgkCo0KOZ6nCY5S68
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    UploadVideoActivity.C99281.this.m38741a(baseViewHolder, compoundButton, z2);
                }
            });
            int status = uploadInfo.getStatus();
            if (status == 1) {
                baseViewHolder.setText(C8607R.C8610id.tv_status, C8607R.string.uploading);
            } else if (status == 2) {
                baseViewHolder.setText(C8607R.C8610id.tv_status, C8607R.string.stopping);
            } else if (status == 3) {
                baseViewHolder.setText(C8607R.C8610id.tv_status, C8607R.string.upload_fail);
            } else if (status == 4) {
                baseViewHolder.setText(C8607R.C8610id.tv_status, C8607R.string.waiting_upload);
            }
            float currentProgress = uploadInfo.getCurrentProgress();
            baseViewHolder.setProgress(C8607R.C8610id.progressBar, (int) currentProgress);
            int i3 = C8607R.C8610id.tv_progress;
            baseViewHolder.setText(i3, C10724x.m35998a(Double.valueOf(currentProgress)) + "%");
            int i4 = C8607R.C8610id.tv_progress;
            if (uploadInfo.getStatus() == 1) {
                z = true;
            }
            baseViewHolder.setVisible(i4, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38742a(BaseViewHolder baseViewHolder, View view) {
            C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30167p, ((UploadInfo) UploadVideoActivity.this.f33333h.get(baseViewHolder.getAdapterPosition())).getTitle());
            EditUploadInfoActivity.m39002a(UploadVideoActivity.this, (UploadInfo) UploadVideoActivity.this.f33333h.get(baseViewHolder.getAdapterPosition()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38741a(BaseViewHolder baseViewHolder, CompoundButton compoundButton, boolean z) {
            if (UploadVideoActivity.this.f33333h != null && UploadVideoActivity.this.f33333h.size() > 0 && UploadVideoActivity.this.f33333h.size() > baseViewHolder.getAdapterPosition()) {
                ((C9929a) UploadVideoActivity.this.f33334i.get(baseViewHolder.getAdapterPosition())).m38736b(z);
                int i = 0;
                for (int i2 = 0; i2 < UploadVideoActivity.this.f33334i.size(); i2++) {
                    if (((C9929a) UploadVideoActivity.this.f33334i.get(i2)).m38737b()) {
                        i++;
                    }
                }
                if (i != 0) {
                    if (i == UploadVideoActivity.this.f33334i.size()) {
                        UploadVideoActivity.this.f33343r = true;
                        UploadVideoActivity.this.f33339n.setText(C8607R.string.txt_cancel_check_all);
                    } else {
                        UploadVideoActivity.this.f33343r = false;
                        UploadVideoActivity.this.f33339n.setText(C8607R.string.txt_check_all);
                    }
                    UploadVideoActivity.this.f33340o.setText(MessageFormat.format("{0}({1})", UploadVideoActivity.this.getString(C8607R.string.txt_delete), Integer.valueOf(i)));
                    return;
                }
                UploadVideoActivity.this.f33340o.setText(C8607R.string.txt_delete);
                UploadVideoActivity.this.f33343r = false;
                UploadVideoActivity.this.f33339n.setText(C8607R.string.txt_check_all);
            }
        }
    }

    /* renamed from: c */
    private void m38747c() {
        this.f33332g = new C99281(C8607R.C8611layout.item_video_upload, this.f33333h);
        this.f33332g.setOnItemClickListener(this);
        this.f33330e.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.f33330e.setAdapter(this.f33332g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f33333h = m38745d();
        if (this.f33333h.size() > 0) {
            m41543a(true);
            this.f33336k.showLoadSuccess();
        } else {
            this.f33336k.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.no_upload_video);
        }
        this.f33332g.setNewData(this.f33333h);
        ArrayList<UploadInfo> arrayList = this.f33333h;
        if (arrayList == null || arrayList.size() <= 0) {
            this.f33336k.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.no_upload_video);
            m41543a(false);
        }
        UploadService.BinderC9926c cVar = this.f33335j;
        if (cVar != null) {
            cVar.m38759a().m38768a(1, -1, this.f33337l);
            return;
        }
        C10722v.m36055a("开始建立上传服务");
        UploadService.m38767a(this, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: a */
    public void mo38571a(View view) {
        super.mo38571a(view);
        this.f33342q = !this.f33342q;
        if (!this.f33342q) {
            C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30166o);
        }
        m38748b(this.f33342q);
        if (this.f33333h != null) {
            for (int i = 0; i < this.f33333h.size(); i++) {
                this.f33334i.get(i).m38738a(this.f33342q);
                this.f33334i.get(i).m38736b(false);
            }
            this.f33332g.notifyDataSetChanged();
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f33342q) {
            mo38571a(this.f28754c);
        } else {
            super.onBackPressed();
        }
    }

    public void onEventMainThread(VideoUploadEvent videoUploadEvent) {
        C8939e b;
        try {
            switch (videoUploadEvent.what) {
                case 1001:
                    if (this.f33335j != null) {
                        UploadInfo a = this.f33335j.m38759a().m38770a();
                        if (a == null) {
                            C10722v.m36055a("获取当前正在上传的文件失败");
                            return;
                        }
                        for (int i = 0; i < this.f33333h.size(); i++) {
                            if (TextUtils.equals(this.f33333h.get(i).getFilePath(), a.getFilePath()) && (b = C8945d.m41273b(a)) != null) {
                                UploadInfo uploadVideoInfo = b.getUploadVideoInfo();
                                uploadVideoInfo.setSplitFileInfo(a.getSplitFileInfo());
                                this.f33333h.set(i, uploadVideoInfo);
                                C10722v.m36055a("更新上传界面：" + i + ConstantUtils.PLACEHOLDER_STR_TWO + uploadVideoInfo.getStatus());
                                this.f33332g.notifyItemChanged(i, new ArrayList());
                                return;
                            }
                        }
                        return;
                    }
                    return;
                case 1002:
                    int intValue = ((Integer) videoUploadEvent.obj).intValue();
                    this.f33333h.get(intValue).setStatus(2);
                    this.f33332g.notifyItemChanged(intValue);
                    return;
                case 1003:
                    ArrayList<C9929a> arrayList = new ArrayList<>(this.f33334i);
                    ArrayList arrayList2 = new ArrayList(this.f33333h);
                    UploadInfo uploadInfo = (UploadInfo) videoUploadEvent.obj;
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList2.size()) {
                            if (TextUtils.equals(uploadInfo.getFilePath(), ((UploadInfo) arrayList2.get(i2)).getFilePath())) {
                                arrayList.remove(i2);
                            } else {
                                i2++;
                            }
                        }
                    }
                    this.f33333h = m38745d();
                    if (this.f33342q) {
                        if (this.f33343r) {
                            for (int i3 = 0; i3 < this.f33333h.size(); i3++) {
                                this.f33334i.get(i3).m38738a(true);
                            }
                        } else {
                            this.f33334i = arrayList;
                        }
                    }
                    this.f33332g.setNewData(this.f33333h);
                    return;
                case 1004:
                    this.f33333h = m38745d();
                    if (this.f33333h.size() > 0) {
                        this.f33336k.showLoadSuccess();
                    } else {
                        this.f33336k.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.no_upload_video);
                    }
                    this.f33332g.setNewData(this.f33333h);
                    UploadService.m38762b(this, this);
                    if (this.f33333h != null && this.f33333h.size() <= 0) {
                        this.f33336k.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.no_upload_video);
                        m41543a(false);
                        m38748b(false);
                        return;
                    }
                    return;
                case 1005:
                case 1006:
                    for (int i4 = 0; i4 < this.f33333h.size(); i4++) {
                        if (this.f33333h.get(i4).getStatus() == 1) {
                            this.f33333h.get(i4).setStatus(3);
                            this.f33332g.notifyItemChanged(i4);
                            return;
                        }
                    }
                    return;
                default:
                    return;
            }
        } catch (Exception e) {
            C10722v.m36055a("事件获取过程中异常", e);
        }
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.upload_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_upload_video;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_select_all, C8607R.C8610id.tv_delete, C8607R.C8610id.tv_upload_video);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33330e = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f33331f = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f33338m = (LinearLayout) findViewById(C8607R.C8610id.ll_edit);
        this.f33339n = (TextView) findViewById(C8607R.C8610id.tv_select_all);
        this.f33340o = (TextView) findViewById(C8607R.C8610id.tv_delete);
        this.f33341p = (TextView) findViewById(C8607R.C8610id.tv_upload_video);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C10722v.m36055a("建立上传服务链接：" + componentName);
        this.f33335j = (UploadService.BinderC9926c) iBinder;
        UploadInfo a = this.f33335j.m38759a().m38770a();
        if (a == null) {
            this.f33335j.m38759a().m38768a(1, -1, this.f33337l);
            return;
        }
        C10722v.m36055a("等待上传：" + a.getFilePath());
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        C10722v.m36055a("断开上传服务链接：" + componentName);
        this.f33335j = null;
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.tv_select_all) {
            if (this.f33333h != null) {
                this.f33343r = !this.f33343r;
                if (this.f33343r) {
                    C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30164m);
                }
                for (int i = 0; i < this.f33333h.size(); i++) {
                    this.f33334i.get(i).m38736b(this.f33343r);
                }
                this.f33332g.notifyDataSetChanged();
                this.f33339n.setText(this.f33343r ? C8607R.string.txt_cancel_check_all : C8607R.string.txt_check_all);
                if (this.f33343r) {
                    this.f33340o.setText(MessageFormat.format("{0}({1})", getString(C8607R.string.txt_delete), Integer.valueOf(this.f33333h.size())));
                } else {
                    this.f33340o.setText(C8607R.string.txt_delete);
                }
            }
        } else if (id == C8607R.C8610id.tv_delete) {
            if (this.f33333h != null) {
                C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30165n);
                for (int i2 = 0; i2 < this.f33333h.size(); i2++) {
                    if (this.f33334i.get(i2).m38737b()) {
                        this.f33335j.m38759a().m38768a(5, i2, this.f33333h.get(i2));
                        C10537c.m36869a(this.f33333h.get(i2).getHash(), 3);
                    }
                }
                this.f33333h = m38745d();
                this.f33332g.setNewData(this.f33333h);
                ArrayList<UploadInfo> arrayList = this.f33333h;
                if (arrayList == null || arrayList.size() <= 0) {
                    this.f33336k.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.no_upload_video);
                    m41543a(false);
                    m38748b(false);
                    return;
                }
                this.f33335j.m38759a().m38768a(1, -1, null);
            }
        } else if (id == C8607R.C8610id.tv_upload_video) {
            C10680c.m36343a(this, (Fragment) null);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        UploadService.BinderC9926c cVar = this.f33335j;
        if (cVar == null) {
            C10650ay.m36472a(C8607R.string.waiting_mins);
            return;
        }
        UploadInfo a = cVar.m38759a().m38770a();
        ArrayList<UploadInfo> arrayList = this.f33333h;
        if (arrayList != null && arrayList.size() > 0 && this.f33333h.size() > i) {
            if (a == null) {
                this.f33335j.m38759a().m38768a(2, i, this.f33333h.get(i));
            } else if (TextUtils.equals(a.getFilePath(), this.f33333h.get(i).getFilePath())) {
                this.f33335j.m38759a().m38768a(3, i, this.f33333h.get(i));
            } else {
                this.f33335j.m38759a().m38768a(4, i, this.f33333h.get(i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C10680c.m36335a(this, intent, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f33335j != null && C10680c.m36334a(this, UploadService.class.getName())) {
            C10722v.m36055a("解除绑定");
            try {
                unbindService(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    private ArrayList<UploadInfo> m38745d() {
        ArrayList<UploadInfo> b = C8945d.m41275b();
        this.f33334i = new ArrayList<>();
        for (int i = 0; i < b.size(); i++) {
            this.f33334i.add(new C9929a(this.f33342q, false));
        }
        return b;
    }

    /* renamed from: b */
    private void m38748b(boolean z) {
        int i = 8;
        if (z) {
            this.f33343r = false;
            this.f33342q = true;
            this.f28754c.setText(C8607R.string.txt_complete);
            this.f33338m.setVisibility(0);
        } else {
            this.f33343r = false;
            this.f33342q = false;
            this.f28754c.setText(C8607R.string.txt_edit);
            this.f33338m.setVisibility(8);
        }
        TextView textView = this.f33341p;
        if (!this.f33342q) {
            i = 0;
        }
        textView.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.mine.UploadVideoActivity$a */
    /* loaded from: classes4.dex */
    public static class C9929a {

        /* renamed from: a */
        private boolean f33345a;

        /* renamed from: b */
        private boolean f33346b;

        C9929a(boolean z, boolean z2) {
            this.f33345a = z;
            this.f33346b = z2;
        }

        /* renamed from: a */
        boolean m38739a() {
            return this.f33345a;
        }

        /* renamed from: a */
        void m38738a(boolean z) {
            this.f33345a = z;
        }

        /* renamed from: b */
        public boolean m38737b() {
            return this.f33346b;
        }

        /* renamed from: b */
        public void m38736b(boolean z) {
            this.f33346b = z;
        }
    }
}
