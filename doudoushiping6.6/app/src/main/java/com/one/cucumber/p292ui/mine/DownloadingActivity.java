package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.Environment;
import android.support.p019v4.widget.NestedScrollView;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.entity.download.PayDownloadEvent;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.video.C10833i;
import de.greenrobot.event.EventBus;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import jaygoo.library.m3u8downloader.C18702e;
import jaygoo.library.m3u8downloader.p476b.C18691e;
import org.xutils.C21620x;
import org.xutils.common.Callback;
import org.xutils.p603ex.DbException;

/* renamed from: com.one.cucumber.ui.mine.DownloadingActivity */
/* loaded from: classes4.dex */
public class DownloadingActivity extends BaseActivity {

    /* renamed from: a */
    private TextView f32935a;

    /* renamed from: b */
    private LinearLayout f32936b;

    /* renamed from: c */
    private TextView f32937c;

    /* renamed from: d */
    private TextView f32938d;

    /* renamed from: e */
    private ListView f32939e;

    /* renamed from: f */
    private TextView f32940f;

    /* renamed from: g */
    private NestedScrollView f32941g;

    /* renamed from: h */
    private C9989d f32942h;

    /* renamed from: i */
    private C9855b f32943i;

    /* renamed from: j */
    private boolean f32944j;

    /* renamed from: k */
    private boolean f32945k;

    /* renamed from: l */
    private boolean f32946l;

    /* renamed from: m */
    private HashMap<Integer, View$OnClickListenerC9853a> f32947m;

    /* renamed from: n */
    private Gloading.Holder f32948n;

    /* renamed from: o */
    private boolean f32949o;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_downloading;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_edit, C8607R.C8610id.tv_check_all, C8607R.C8610id.tv_delete);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32935a = (TextView) findViewById(C8607R.C8610id.tv_edit);
        this.f32936b = (LinearLayout) findViewById(C8607R.C8610id.ll_edit);
        this.f32937c = (TextView) findViewById(C8607R.C8610id.tv_check_all);
        this.f32938d = (TextView) findViewById(C8607R.C8610id.tv_delete);
        this.f32939e = (ListView) findViewById(C8607R.C8610id.lv_downloading);
        this.f32940f = (TextView) findViewById(C8607R.C8610id.tv_storage);
        this.f32941g = (NestedScrollView) findViewById(C8607R.C8610id.nestedScrollView);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_edit) {
            this.f32944j = !this.f32944j;
            m39033e();
            m39031f();
        } else if (id == C8607R.C8610id.tv_check_all) {
            this.f32945k = !this.f32945k;
            if (!(this.f32942h.f33602c == null || this.f32942h.f33602c.size() == 0)) {
                for (int i = 0; i < this.f32942h.f33602c.size(); i++) {
                    this.f32942h.f33602c.get(i).setChecked(this.f32945k);
                }
                this.f32943i.notifyDataSetChanged();
            }
            if (this.f32945k) {
                this.f32937c.setText(getString(C8607R.string.txt_cancel_check_all));
            } else {
                this.f32937c.setText(getString(C8607R.string.txt_check_all));
            }
            m39041b();
        } else if (id == C8607R.C8610id.tv_delete && m39048a()) {
            m39027h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m39037c() {
        String a = C10724x.m35999a(Environment.getExternalStorageDirectory().getFreeSpace() / 1024);
        String a2 = C10724x.m35999a(Environment.getExternalStorageDirectory().getTotalSpace() / 1024);
        TextView textView = this.f32940f;
        textView.setText(Html.fromHtml(String.format(getString(C8607R.string.txt_storage_used) + "<font color=" + getResources().getColor(C8607R.color.dd_theme) + ">%1$s</font>" + getString(C8607R.string.txt_storage_free) + "<font color=" + getResources().getColor(C8607R.color.dd_theme) + ">%2$s</font>", a, a2)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m39035d();
        m39037c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m39035d() {
        if (this.f32942h.m38517b() == 0) {
            this.f32940f.setVisibility(8);
            this.f32935a.setVisibility(8);
            this.f32948n.showEmpty(C8607R.C8609drawable.interaction_page_history_empty_img, C8607R.string.txt_empty_download);
            return;
        }
        this.f32940f.setVisibility(0);
        this.f32948n.showLoadSuccess();
    }

    /* renamed from: a */
    public static void m39047a(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, DownloadingActivity.class);
        context.startActivity(intent);
    }

    /* renamed from: e */
    private void m39033e() {
        if (this.f32944j) {
            this.f32935a.setText(getResources().getString(C8607R.string.txt_complete));
            this.f32935a.setVisibility(0);
            this.f32936b.setVisibility(0);
        } else {
            this.f32935a.setText(getResources().getString(C8607R.string.txt_edit));
            this.f32936b.setVisibility(8);
        }
        if (!(this.f32942h.f33602c == null || this.f32942h.f33602c.size() == 0)) {
            for (int i = 0; i < this.f32942h.f33602c.size(); i++) {
                this.f32942h.f33602c.get(i).setChecked(false);
            }
            this.f32943i.notifyDataSetChanged();
        }
        this.f32945k = false;
        if (this.f32945k) {
            this.f32937c.setText(getString(C8607R.string.txt_cancel_check_all));
        } else {
            this.f32937c.setText(getString(C8607R.string.txt_check_all));
        }
        m39041b();
    }

    /* renamed from: f */
    private void m39031f() {
        this.f32943i.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f32942h = C9989d.m38529a();
        this.f32943i = new C9855b();
        this.f32939e.setAdapter((ListAdapter) this.f32943i);
        this.f32947m = new HashMap<>();
        setStatusBarFullScreen();
        this.f32941g.setOnTouchListener(new View.OnTouchListener() { // from class: com.one.cucumber.ui.mine.DownloadingActivity.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 1) {
                    DownloadingActivity.this.f32946l = true;
                } else {
                    DownloadingActivity.this.f32946l = false;
                }
                return false;
            }
        });
        m39025i();
        this.f32948n = Gloading.getDefault().wrap(this.f32941g).withRetry(new Runnable() { // from class: com.one.cucumber.ui.mine.DownloadingActivity.2
            @Override // java.lang.Runnable
            public void run() {
            }
        });
        this.f32948n.showLoading();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.mine.DownloadingActivity$b */
    /* loaded from: classes4.dex */
    public class C9855b extends BaseAdapter {

        /* renamed from: b */
        private Context f32969b;

        /* renamed from: c */
        private final LayoutInflater f32970c;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        private C9855b() {
            this.f32969b = DownloadingActivity.this.getBaseContext();
            this.f32970c = LayoutInflater.from(this.f32969b);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (DownloadingActivity.this.f32942h == null) {
                return 0;
            }
            return DownloadingActivity.this.f32942h.m38517b();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return DownloadingActivity.this.f32942h.m38528a(i);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x00e9  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0135  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0137  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0145  */
        @Override // android.widget.Adapter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.view.View getView(int r25, android.view.View r26, android.view.ViewGroup r27) {
            /*
                Method dump skipped, instructions count: 331
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.p292ui.mine.DownloadingActivity.C9855b.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
        }
    }

    /* renamed from: com.one.cucumber.ui.mine.DownloadingActivity$a */
    /* loaded from: classes4.dex */
    public class View$OnClickListenerC9853a extends AbstractC9991f implements View.OnClickListener {

        /* renamed from: b */
        TextView f32954b;

        /* renamed from: c */
        TextView f32955c;

        /* renamed from: d */
        ImageView f32956d;

        /* renamed from: e */
        TextView f32957e;

        /* renamed from: f */
        ProgressBar f32958f;

        /* renamed from: g */
        ImageView f32959g;

        /* renamed from: h */
        ImageView f32960h;

        /* renamed from: i */
        ImageView f32961i;

        /* renamed from: j */
        ImageView f32962j;

        /* renamed from: k */
        TextView f32963k;

        /* renamed from: l */
        TextView f32964l;

        /* renamed from: e */
        public void m39014e() {
            this.f32960h.setVisibility(DownloadingActivity.this.f32944j ? 0 : 8);
        }

        public View$OnClickListenerC9853a(View view, C9988c cVar) {
            super(view, cVar);
            this.f32954b = (TextView) view.findViewById(C8607R.C8610id.tv_title);
            this.f32955c = (TextView) view.findViewById(C8607R.C8610id.tv_status);
            this.f32956d = (ImageView) view.findViewById(C8607R.C8610id.iv_status);
            this.f32957e = (TextView) view.findViewById(C8607R.C8610id.tv_length);
            this.f32958f = (ProgressBar) view.findViewById(C8607R.C8610id.pb_loading);
            this.f32959g = (ImageView) view.findViewById(C8607R.C8610id.iv_img);
            this.f32960h = (ImageView) view.findViewById(C8607R.C8610id.iv_check);
            this.f32961i = (ImageView) view.findViewById(C8607R.C8610id.iv_frame);
            this.f32962j = (ImageView) view.findViewById(C8607R.C8610id.iv_vip);
            this.f32963k = (TextView) view.findViewById(C8607R.C8610id.iv_pay);
            this.f32964l = (TextView) view.findViewById(C8607R.C8610id.tv_mins);
            this.f32954b.setOnClickListener(this);
            this.f32955c.setOnClickListener(this);
            this.f32957e.setOnClickListener(this);
            this.f32958f.setOnClickListener(this);
            this.f32960h.setOnClickListener(this);
            this.f32961i.setOnClickListener(this);
            m39013f();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            int i2;
            String str;
            String str2;
            View$OnClickListenerC9853a aVar;
            int i3;
            if (!DownloadingActivity.this.f32944j) {
                DownloadState state = this.f33607a.getState();
                try {
                    this.f33607a.setRetryStatus(0);
                    DownloadingActivity.this.f32942h.m38527a(this.f33607a);
                } catch (DbException e) {
                    e.printStackTrace();
                }
                int id = view.getId();
                if (id != C8607R.C8610id.iv_frame) {
                    if ((id == C8607R.C8610id.tv_title || id == C8607R.C8610id.tv_length || id == C8607R.C8610id.tv_status || id == C8607R.C8610id.pb_loading) && C10833i.m35636b(this.f33607a.getUrl())) {
                        switch (state) {
                            case ERROR:
                            case PREPARE:
                            case STOPPED:
                                try {
                                    if (!DownloadingActivity.this.f32942h.m38512d()) {
                                        for (int i4 = 0; i4 < DownloadingActivity.this.f32942h.m38517b(); i4++) {
                                            C9988c a = DownloadingActivity.this.f32942h.m38528a(i4);
                                            if (!(a.getState() == DownloadState.STARTED || a.getState() == DownloadState.WAITING)) {
                                            }
                                            C18702e.m14791a().m14781b(a.getUrl());
                                            try {
                                                a.setState(DownloadState.PREPARE);
                                                DownloadingActivity.this.f32942h.m38527a(a);
                                            } catch (DbException e2) {
                                                e2.printStackTrace();
                                            }
                                            try {
                                                this.f33607a.setState(DownloadState.STOPPED);
                                                DownloadingActivity.this.f32942h.m38527a(this.f33607a);
                                            } catch (DbException e3) {
                                                e3.printStackTrace();
                                            }
                                        }
                                    }
                                    try {
                                        C9989d.m38529a().m38520a(this.f33607a.getUrl(), this.f33607a.getEncryKey(), (int) this.f33607a.getDownloadId(), this.f33607a.getDownId(), this.f33607a.isChecked(), this.f33607a.getCover(), this.f33607a.getFileLength(), this.f33607a.getLabel(), this.f33607a.getFileSavePath(), this.f33607a.getCoverFileSavePath(), this.f33607a.isAutoResume(), this.f33607a.isAutoRename(), this.f33607a.getVipFlag(), this.f33607a.getPayFlag(), this.f33607a.getMins(), this, this.f33607a.isSquareVideo());
                                        m39013f();
                                        i2 = C98524.f32953a[state.ordinal()];
                                        i = 1;
                                    } catch (DbException unused) {
                                        i = 1;
                                    }
                                } catch (DbException unused2) {
                                    i = 1;
                                    Toast.makeText(C21620x.app(), "添加下载失败", i).show();
                                    return;
                                }
                                try {
                                    if (i2 != 1) {
                                        i3 = 2;
                                        if (i2 == 2) {
                                            try {
                                                String[] strArr = new String[2];
                                                strArr[0] = C9025c.C9102z.C9105c.f30091h;
                                                aVar = this;
                                                strArr[1] = DownloadingActivity.this.getString(C8607R.string.my_prepare);
                                                str = "我的";
                                                str2 = C9025c.C9102z.C9105c.f30084a;
                                                C8932e.m41311a(str, str2, strArr);
                                            } catch (DbException unused3) {
                                                Toast.makeText(C21620x.app(), "添加下载失败", i).show();
                                                return;
                                            }
                                        } else if (i2 != 3) {
                                            aVar = this;
                                            str = "我的";
                                            str2 = C9025c.C9102z.C9105c.f30084a;
                                        } else {
                                            aVar = this;
                                            str = "我的";
                                            str2 = C9025c.C9102z.C9105c.f30084a;
                                        }
                                        C8932e.m41311a(str, str2, C9025c.C9102z.C9105c.f30091h, DownloadingActivity.this.getString(C8607R.string.my_pause));
                                    } else {
                                        aVar = this;
                                        str = "我的";
                                        str2 = C9025c.C9102z.C9105c.f30084a;
                                        i3 = 2;
                                        C8932e.m41311a(str, str2, C9025c.C9102z.C9105c.f30091h, DownloadingActivity.this.getString(C8607R.string.my_error));
                                    }
                                    String[] strArr2 = new String[i3];
                                    strArr2[0] = C9025c.C9102z.C9105c.f30092i;
                                    strArr2[1] = DownloadingActivity.this.getString(C8607R.string.my_downloading);
                                    C8932e.m41311a(str, str2, strArr2);
                                    return;
                                } catch (DbException unused4) {
                                    Toast.makeText(C21620x.app(), "添加下载失败", i).show();
                                    return;
                                }
                            case STARTED:
                            case WAITING:
                            case LOADING:
                                C18702e.m14791a().m14781b(this.f33607a.getUrl());
                                try {
                                    this.f33607a.setState(DownloadState.STOPPED);
                                    DownloadingActivity.this.f32942h.m38527a(this.f33607a);
                                    C8932e.m41311a("我的", C9025c.C9102z.C9105c.f30084a, C9025c.C9102z.C9105c.f30091h, DownloadingActivity.this.getString(C8607R.string.my_downloading));
                                    C8932e.m41311a("我的", C9025c.C9102z.C9105c.f30084a, C9025c.C9102z.C9105c.f30092i, DownloadingActivity.this.getString(C8607R.string.my_pause));
                                } catch (DbException e4) {
                                    e4.printStackTrace();
                                }
                                m39013f();
                                break;
                            case FINISHED:
                                Toast.makeText(C21620x.app(), "已经下载完成", 1).show();
                                break;
                        }
                    }
                } else if (this.f32956d.getVisibility() == 0) {
                    m39012g();
                }
            } else {
                DownloadingActivity.this.m39043a(this.f33607a, this.f32960h);
            }
        }

        @Override // com.one.cucumber.p292ui.mine.AbstractC9991f
        /* renamed from: a */
        public void mo38509a(C9988c cVar) {
            super.mo38509a(cVar);
            m39013f();
        }

        @Override // com.one.cucumber.p292ui.mine.AbstractC9991f
        /* renamed from: a */
        public void mo38511a() {
            m39013f();
        }

        @Override // com.one.cucumber.p292ui.mine.AbstractC9991f
        /* renamed from: b */
        public void mo38505b() {
            m39013f();
        }

        @Override // com.one.cucumber.p292ui.mine.AbstractC9991f
        /* renamed from: a */
        public void mo38510a(long j, long j2) {
            m39013f();
        }

        @Override // com.one.cucumber.p292ui.mine.AbstractC9991f
        /* renamed from: a */
        public void mo38508a(File file) {
            m39013f();
        }

        @Override // com.one.cucumber.p292ui.mine.AbstractC9991f
        /* renamed from: a */
        public void mo38507a(Throwable th, boolean z) {
            if (th != null) {
                if (th.getMessage() != null && th.getMessage().equals("磁盘容量不足，请清理空间再试")) {
                    C10650ay.m36467a(th.getMessage());
                } else if (!C10680c.m36261w()) {
                    C10650ay.m36472a(C8607R.string.network_disconnnect);
                }
            }
            m39013f();
        }

        @Override // com.one.cucumber.p292ui.mine.AbstractC9991f
        /* renamed from: c */
        public void mo38504c() {
            m39013f();
        }

        @Override // com.one.cucumber.p292ui.mine.AbstractC9991f
        /* renamed from: a */
        public void mo38506a(Callback.CancelledException cancelledException) {
            m39013f();
        }

        /* renamed from: com.one.cucumber.ui.mine.DownloadingActivity$a$a */
        /* loaded from: classes4.dex */
        public class C9854a extends ClipDrawable {

            /* renamed from: a */
            public GradientDrawable f32966a;

            public C9854a(GradientDrawable gradientDrawable, int i, int i2) {
                super(gradientDrawable, i, i2);
                this.f32966a = gradientDrawable;
            }
        }

        /* renamed from: f */
        public void m39013f() {
            GradientDrawable gradientDrawable;
            if (this.f33607a.getState() == DownloadState.FINISHED || !DownloadingActivity.this.f32946l) {
                DownloadingActivity.this.m39037c();
                this.f32954b.setText(this.f33607a.getLabel().split("\\.")[0]);
                LayerDrawable layerDrawable = (LayerDrawable) this.f32958f.getProgressDrawable();
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908301);
                if (findDrawableByLayerId == null || !(findDrawableByLayerId instanceof C9854a)) {
                    GradientDrawable gradientDrawable2 = (GradientDrawable) DownloadingActivity.this.mContext.getResources().getDrawable(C8607R.C8609drawable.shape_progressbar_for);
                    layerDrawable.setDrawableByLayerId(16908301, new C9854a(gradientDrawable2, 3, 1));
                    gradientDrawable = gradientDrawable2;
                } else {
                    gradientDrawable = ((C9854a) findDrawableByLayerId).f32966a;
                }
                if (C10833i.m35636b(this.f33607a.getUrl())) {
                    TextView textView = this.f32957e;
                    textView.setText(C10724x.m35999a((float) this.f33607a.getDownloadLenght()) + "/" + C10724x.m35999a(this.f33607a.getFileLength()));
                }
                switch (this.f33607a.getState()) {
                    case ERROR:
                        this.f32955c.setText(C21620x.app().getString(C8607R.string.my_error));
                        gradientDrawable.setColor(DownloadingActivity.this.mContext.getResources().getColor(C8607R.color.theme));
                        this.f32955c.setTextColor(DownloadingActivity.this.mContext.getResources().getColor(C8607R.color.title));
                        break;
                    case PREPARE:
                        this.f32955c.setText(C21620x.app().getString(C8607R.string.my_prepare));
                        gradientDrawable.setColor(DownloadingActivity.this.mContext.getResources().getColor(C8607R.color.desc));
                        this.f32955c.setTextColor(DownloadingActivity.this.mContext.getResources().getColor(C8607R.color.desc));
                        break;
                    case STOPPED:
                        this.f32955c.setText(C21620x.app().getString(C8607R.string.my_pause));
                        gradientDrawable.setColor(DownloadingActivity.this.mContext.getResources().getColor(C8607R.color.desc));
                        this.f32955c.setTextColor(DownloadingActivity.this.mContext.getResources().getColor(C8607R.color.desc));
                        break;
                    case STARTED:
                        this.f32955c.setText(DownloadingActivity.this.getString(C8607R.string.my_downloading));
                        this.f32955c.setTextColor(DownloadingActivity.this.getResources().getColor(C8607R.color.desc));
                        gradientDrawable.setColor(DownloadingActivity.this.mContext.getResources().getColor(C8607R.color.theme));
                        break;
                    case WAITING:
                    case LOADING:
                        this.f32955c.setText(C21620x.app().getString(C8607R.string.my_loading));
                        gradientDrawable.setColor(DownloadingActivity.this.mContext.getResources().getColor(C8607R.color.desc));
                        this.f32955c.setTextColor(DownloadingActivity.this.mContext.getResources().getColor(C8607R.color.desc));
                        break;
                    case FINISHED:
                        this.f32955c.setText(C21620x.app().getString(C8607R.string.my_finished));
                        break;
                    default:
                        this.f32955c.setText(C21620x.app().getString(C8607R.string.my_downloading));
                        break;
                }
                this.f32958f.setProgress(this.f33607a.getProgress());
                DownloadingActivity.this.f32943i.notifyDataSetChanged();
                if (!DownloadingActivity.this.f32949o) {
                    DownloadingActivity.this.m39035d();
                }
            }
        }

        /* renamed from: g */
        private void m39012g() {
            try {
                Long.valueOf(this.f33607a.getEncryKey()).longValue();
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39043a(C9988c cVar, ImageView imageView) {
        if (cVar.isChecked()) {
            imageView.setBackgroundResource(C8607R.C8609drawable.common_icon_normal_circle);
            cVar.setChecked(false);
        } else {
            imageView.setBackgroundResource(C8607R.C8609drawable.common_icon_selected_circle_yellow);
            cVar.setChecked(true);
        }
        m39029g();
        if (this.f32945k) {
            this.f32937c.setText(getString(C8607R.string.txt_cancel_check_all));
        } else {
            this.f32937c.setText(getString(C8607R.string.txt_check_all));
        }
        m39041b();
    }

    /* renamed from: g */
    private void m39029g() {
        if (!(this.f32942h.f33602c == null || this.f32942h.f33602c.size() == 0)) {
            for (int i = 0; i < this.f32942h.f33602c.size(); i++) {
                if (!this.f32942h.f33602c.get(i).isChecked()) {
                    this.f32945k = false;
                    return;
                }
            }
        }
        this.f32945k = true;
    }

    /* renamed from: a */
    public boolean m39048a() {
        for (int i = 0; i < this.f32942h.f33602c.size(); i++) {
            if (this.f32942h.f33602c.get(i).isChecked()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private void m39027h() {
        this.f32949o = true;
        this.f32948n.showLoading();
        this.f32935a.setClickable(false);
        this.f32937c.setClickable(false);
        this.f32938d.setClickable(false);
        this.f32939e.setClickable(false);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f32942h.f33602c.size(); i++) {
            C9988c cVar = this.f32942h.f33602c.get(i);
            if (cVar.isChecked()) {
                if (C10833i.m35636b(cVar.getUrl())) {
                    C10723w.m36039a(new File(C18702e.m14791a().m14775e(cVar.getFileName())).getParentFile().getAbsolutePath(), true);
                    EventBus.getDefault().post(new PayDownloadEvent(cVar));
                } else {
                    m39042a(cVar.getFileSavePath());
                    m39038b(cVar.getFileSavePath());
                }
                C18691e.m14856a(cVar.getUrl(), "");
                m39042a(cVar.getCoverFileSavePath());
                m39038b(cVar.getCoverFileSavePath());
                arrayList.add(cVar);
            }
        }
        try {
            this.f32942h.m38519a(arrayList);
        } catch (DbException unused) {
            Toast.makeText(C21620x.app(), "移除任务失败", 1).show();
        }
        this.f32943i = new C9855b();
        this.f32939e.setAdapter((ListAdapter) this.f32943i);
        m39025i();
        m39041b();
        this.f32939e.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.mine.DownloadingActivity.3
            @Override // java.lang.Runnable
            public void run() {
                DownloadingActivity.this.m39035d();
                DownloadingActivity.this.f32949o = false;
                C10650ay.m36467a(DownloadingActivity.this.getString(C8607R.string.txt_download_del_success));
            }
        }, 1000L);
        this.f32935a.setClickable(true);
        this.f32937c.setClickable(true);
        this.f32938d.setClickable(true);
        this.f32939e.setClickable(true);
    }

    /* renamed from: i */
    private void m39025i() {
        if (this.f32942h.f33602c.size() == 0) {
            this.f32944j = false;
            m39033e();
            this.f32935a.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m39042a(String str) {
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            file.delete();
        }
    }

    /* renamed from: b */
    public void m39038b(String str) {
        File file = new File(str + ".tmp");
        if (file.exists() && file.isFile()) {
            file.delete();
        }
    }

    /* renamed from: b */
    public void m39041b() {
        int i = 0;
        for (int i2 = 0; i2 < this.f32942h.f33602c.size(); i2++) {
            if (this.f32942h.f33602c.get(i2).isChecked()) {
                i++;
            }
        }
        if (i != 0) {
            TextView textView = this.f32938d;
            textView.setText(getString(C8607R.string.txt_delete) + " (" + i + ")");
            this.f32938d.setTextColor(getResources().getColor(C8607R.color.desc));
            return;
        }
        this.f32938d.setText(getString(C8607R.string.txt_delete));
        this.f32938d.setTextColor(getResources().getColor(C8607R.color.desc));
    }
}
