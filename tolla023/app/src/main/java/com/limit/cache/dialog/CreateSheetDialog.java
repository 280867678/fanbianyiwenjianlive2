package com.limit.cache.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.dialog.AbsDialogFragment;
import com.basics.frame.widget.C3412i;
import com.blankj.utilcode.util.C3460l;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.gyf.immersionbar.C5160h;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.SheetFolderAdapter;
import com.limit.cache.bean.SheetFolder;
import com.limit.cache.bean.SheetFolderList;
import com.limit.cache.p341d.C5483m;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1493w;

/* loaded from: classes.dex */
public class CreateSheetDialog extends AbsDialogFragment {

    /* renamed from: a */
    private String f23227a;

    /* renamed from: b */
    private Activity f23228b;

    /* renamed from: c */
    private RecyclerView f23229c;

    /* renamed from: d */
    private View f23230d;

    /* renamed from: e */
    private SheetFolderAdapter f23231e;

    /* renamed from: f */
    private EditText f23232f;

    /* renamed from: g */
    private View f23233g;

    /* renamed from: h */
    private boolean f23234h;

    /* renamed from: i */
    private AbstractC5512d f23235i;

    /* renamed from: j */
    private boolean f23236j;

    /* renamed from: k */
    private View f23237k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.CreateSheetDialog$a */
    /* loaded from: classes.dex */
    public class C5509a extends AbstractC5583c<SheetFolderList> {
        C5509a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            CreateSheetDialog.this.f23231e.setEmptyView(C1478j.m21690d(CreateSheetDialog.this.f23228b, CreateSheetDialog.this.f23229c));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(SheetFolderList sheetFolderList) {
            if (sheetFolderList.getList().isEmpty()) {
                CreateSheetDialog.this.f23230d.setVisibility(0);
            } else {
                CreateSheetDialog.this.f23231e.setNewData(sheetFolderList.getList());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.CreateSheetDialog$b */
    /* loaded from: classes.dex */
    public class C5510b extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ SheetFolder f23239d;

        /* renamed from: e */
        final /* synthetic */ BaseQuickAdapter f23240e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5510b(Activity activity, boolean z, SheetFolder sheetFolder, BaseQuickAdapter baseQuickAdapter) {
            super(activity, z);
            this.f23239d = sheetFolder;
            this.f23240e = baseQuickAdapter;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            CreateSheetDialog.this.setCancelable(true);
            if (!CreateSheetDialog.this.isDetached()) {
                C1467b0.m21713e(ApplicationC5437b.f23061h, CreateSheetDialog.this.getString(R.string.collect_success));
            }
            C8162c.m177c().m168l(new C5483m(Integer.parseInt(CreateSheetDialog.this.f23227a)));
            SheetFolder sheetFolder = this.f23239d;
            sheetFolder.setVideo_num(sheetFolder.getVideo_num() + 1);
            this.f23240e.notifyDataSetChanged();
            CreateSheetDialog.this.f23236j = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.CreateSheetDialog$c */
    /* loaded from: classes.dex */
    public class C5511c extends AbstractC5583c<SheetFolder> {
        C5511c(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(SheetFolder sheetFolder) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, "创建成功");
            C3460l.m15282c(CreateSheetDialog.this.f23232f);
            CreateSheetDialog.this.f23233g.setVisibility(8);
            CreateSheetDialog.this.f23232f.setText("");
            if (CreateSheetDialog.this.f23234h) {
                CreateSheetDialog.this.m8134Z();
                return;
            }
            if (CreateSheetDialog.this.f23235i != null) {
                CreateSheetDialog.this.f23235i.mo5975a(sheetFolder);
            }
            CreateSheetDialog.this.dismiss();
        }
    }

    /* renamed from: com.limit.cache.dialog.CreateSheetDialog$d */
    /* loaded from: classes.dex */
    public interface AbstractC5512d {
        /* renamed from: a */
        void mo5975a(SheetFolder sheetFolder);
    }

    public CreateSheetDialog(Activity activity) {
        this.f23228b = activity;
    }

    public CreateSheetDialog(Activity activity, String str, boolean z) {
        this.f23228b = activity;
        this.f23227a = str;
        this.f23234h = z;
    }

    /* renamed from: Y */
    private void m8135Y() {
        if (TextUtils.isEmpty(this.f23232f.getText().toString())) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, "请输入文件夹标题");
        } else if (this.f23232f.getText().toString().trim().length() < 2) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, "文件夹名长度为2-12字符");
        } else {
            C5594i.m7839b().m7874q(this.f23232f.getText().toString().trim()).m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23228b)).mo2505d(new C5511c(this.f23228b, true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public void m8134Z() {
        C5594i.m7839b().m7966E().m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23228b)).mo2505d(new C5509a(this.f23228b, false));
    }

    /* renamed from: a0 */
    private void m8133a0() {
        this.f23229c = (RecyclerView) findViewById(R.id.recyclerView);
        this.f23230d = findViewById(R.id.emptyView);
        View findViewById = findViewById(R.id.iv_cancel);
        this.f23237k = findViewById(R.id.tvCreate);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        this.f23233g = findViewById(R.id.ll_notice);
        this.f23232f = (EditText) findViewById(R.id.et_title);
        this.f23231e = new SheetFolderAdapter(R.layout.item_folder);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f23228b);
        this.f23231e = new SheetFolderAdapter(R.layout.item_folder);
        this.f23229c.setLayoutManager(linearLayoutManager);
        this.f23229c.setAdapter(this.f23231e);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateSheetDialog.this.m8131c0(view);
            }
        });
        this.f23237k.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateSheetDialog.this.m8129e0(view);
            }
        });
        ((TextView) findViewById(R.id.bt_create)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateSheetDialog.this.m8127g0(view);
            }
        });
        if (this.f23234h) {
            textView.setText(R.string.select_folder);
        } else {
            textView.setText(R.string.create_folder);
            this.f23233g.setVisibility(0);
        }
        this.f23231e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.dialog.g
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CreateSheetDialog.this.m8125i0(baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b0 */
    public /* synthetic */ void m8131c0(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d0 */
    public /* synthetic */ void m8129e0(View view) {
        this.f23233g.setVisibility(0);
        view.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f0 */
    public /* synthetic */ void m8127g0(View view) {
        if (C3412i.m15482a()) {
            m8135Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h0 */
    public /* synthetic */ void m8125i0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        setCancelable(false);
        SheetFolder sheetFolder = (SheetFolder) baseQuickAdapter.getItem(i);
        if (!this.f23236j) {
            C5594i.m7839b().m7911d1(this.f23227a, sheetFolder.getId()).m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23228b)).mo2505d(new C5510b(this.f23228b, true, sheetFolder, baseQuickAdapter));
        } else {
            C1467b0.m21713e(ApplicationC5437b.f23061h, "该影片已收藏");
        }
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected boolean canCancel() {
        return true;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getDialogStyle() {
        return R.style.friend_dialog;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_mv_des;
    }

    /* renamed from: j0 */
    public void m8124j0(AbstractC5512d abstractC5512d) {
        this.f23235i = abstractC5512d;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C5160h.m9299r0(this).m9355E();
        m8133a0();
        if (this.f23234h) {
            m8134Z();
            return;
        }
        this.f23237k.setVisibility(8);
        C3460l.m15281d(this.f23232f);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.height = (displayMetrics.heightPixels / 2) + 150;
        attributes.gravity |= 80;
        window.setAttributes(attributes);
    }
}
