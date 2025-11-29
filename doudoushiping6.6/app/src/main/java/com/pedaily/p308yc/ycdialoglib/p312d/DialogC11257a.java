package com.pedaily.p308yc.ycdialoglib.p312d;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.pedaily.p308yc.ycdialoglib.C11235R;
import java.util.List;

/* renamed from: com.pedaily.yc.ycdialoglib.d.a */
/* loaded from: classes4.dex */
public class DialogC11257a extends Dialog implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: a */
    private AbstractC11261c f38506a;

    /* renamed from: b */
    private AbstractC11260b f38507b;

    /* renamed from: c */
    private Activity f38508c;

    /* renamed from: d */
    private List<String> f38509d;

    /* renamed from: e */
    private String f38510e;

    /* renamed from: f */
    private boolean f38511f = false;

    /* renamed from: g */
    private int f38512g;

    /* renamed from: h */
    private int f38513h;

    /* renamed from: com.pedaily.yc.ycdialoglib.d.a$b */
    /* loaded from: classes4.dex */
    public interface AbstractC11260b {
        /* renamed from: a */
        void m34085a(View view);
    }

    /* renamed from: com.pedaily.yc.ycdialoglib.d.a$c */
    /* loaded from: classes4.dex */
    public interface AbstractC11261c {
        /* renamed from: a */
        void m34084a(AdapterView<?> adapterView, View view, int i, long j);
    }

    /* renamed from: com.pedaily.yc.ycdialoglib.d.a$d */
    /* loaded from: classes4.dex */
    public static class C11262d {

        /* renamed from: a */
        TextView f38519a;
    }

    public DialogC11257a(Activity activity, int i, AbstractC11261c cVar, List<String> list) {
        super(activity, i);
        this.f38508c = activity;
        this.f38506a = cVar;
        this.f38509d = list;
        setCanceledOnTouchOutside(true);
    }

    public DialogC11257a(Activity activity, int i, AbstractC11261c cVar, AbstractC11260b bVar, List<String> list) {
        super(activity, i);
        this.f38508c = activity;
        this.f38506a = cVar;
        this.f38507b = bVar;
        this.f38509d = list;
        setCanceledOnTouchOutside(false);
    }

    public DialogC11257a(Activity activity, int i, AbstractC11261c cVar, List<String> list, String str) {
        super(activity, i);
        this.f38508c = activity;
        this.f38506a = cVar;
        this.f38509d = list;
        this.f38510e = str;
        setCanceledOnTouchOutside(true);
    }

    public DialogC11257a(Activity activity, int i, AbstractC11261c cVar, AbstractC11260b bVar, List<String> list, String str) {
        super(activity, i);
        this.f38508c = activity;
        this.f38506a = cVar;
        this.f38507b = bVar;
        this.f38509d = list;
        this.f38510e = str;
        setCanceledOnTouchOutside(true);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutInflater().inflate(C11235R.C11239layout.view_dialog_select, (ViewGroup) null), new ViewGroup.LayoutParams(-1, -2));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(C11235R.style.main_menu_animStyle);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = this.f38508c.getWindowManager().getDefaultDisplay().getHeight();
            attributes.width = -1;
            attributes.height = -2;
            onWindowAttributesChanged(attributes);
        }
        m34094a();
    }

    /* renamed from: a */
    private void m34094a() {
        C11259a aVar = new C11259a(this.f38509d);
        ListView listView = (ListView) findViewById(C11235R.C11238id.dialog_list);
        TextView textView = (TextView) findViewById(C11235R.C11238id.mTv_Title);
        listView.setOnItemClickListener(this);
        listView.setAdapter((ListAdapter) aVar);
        ((Button) findViewById(C11235R.C11238id.mBtn_Cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.pedaily.yc.ycdialoglib.d.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DialogC11257a.this.f38507b != null) {
                    DialogC11257a.this.f38507b.m34085a(view);
                }
                DialogC11257a.this.dismiss();
            }
        });
        if (!TextUtils.isEmpty(this.f38510e)) {
            textView.setVisibility(0);
            textView.setText(this.f38510e);
            return;
        }
        textView.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f38506a.m34084a(adapterView, view, i, j);
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.pedaily.yc.ycdialoglib.d.a$a */
    /* loaded from: classes4.dex */
    public class C11259a extends BaseAdapter {

        /* renamed from: b */
        private List<String> f38516b;

        /* renamed from: c */
        private C11262d f38517c;

        /* renamed from: d */
        private LayoutInflater f38518d;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        C11259a(List<String> list) {
            this.f38516b = list;
            this.f38518d = DialogC11257a.this.f38508c.getLayoutInflater();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f38516b.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.f38516b.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                this.f38517c = new C11262d();
                view = this.f38518d.inflate(C11235R.C11239layout.view_dialog_item, (ViewGroup) null);
                this.f38517c.f38519a = (TextView) view.findViewById(C11235R.C11238id.dialog_item_bt);
                view.setTag(this.f38517c);
            } else {
                this.f38517c = (C11262d) view.getTag();
            }
            this.f38517c.f38519a.setText(this.f38516b.get(i));
            if (!DialogC11257a.this.f38511f) {
                DialogC11257a aVar = DialogC11257a.this;
                aVar.f38512g = aVar.f38508c.getResources().getColor(C11235R.color.grayText);
                DialogC11257a aVar2 = DialogC11257a.this;
                aVar2.f38513h = aVar2.f38508c.getResources().getColor(C11235R.color.grayText);
            }
            if (1 == this.f38516b.size()) {
                this.f38517c.f38519a.setTextColor(DialogC11257a.this.f38512g);
                this.f38517c.f38519a.setBackgroundResource(C11235R.C11237drawable.shape_dialog_item_bg_only);
            } else if (i == 0) {
                this.f38517c.f38519a.setTextColor(DialogC11257a.this.f38512g);
                this.f38517c.f38519a.setBackgroundResource(C11235R.C11237drawable.select_dialog_item_bg_top);
            } else if (i == this.f38516b.size() - 1) {
                this.f38517c.f38519a.setTextColor(DialogC11257a.this.f38513h);
                this.f38517c.f38519a.setBackgroundResource(C11235R.C11237drawable.select_dialog_item_bg_buttom);
            } else {
                this.f38517c.f38519a.setTextColor(DialogC11257a.this.f38513h);
                this.f38517c.f38519a.setBackgroundResource(C11235R.C11237drawable.select_dialog_item_bg_center);
            }
            return view;
        }
    }

    /* renamed from: a */
    public void m34093a(int i, int i2) {
        this.f38512g = i;
        this.f38513h = i2;
        this.f38511f = true;
    }
}
