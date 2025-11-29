package e.c.a.k;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import e.c.a.k.p;
import me.pzyhe.gdlrup.R;

/* compiled from: DialogUtil.java */
/* loaded from: classes.dex */
public class p {

    /* compiled from: DialogUtil.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f8581a;

        /* renamed from: b  reason: collision with root package name */
        public String f8582b;

        /* renamed from: c  reason: collision with root package name */
        public String f8583c;

        /* renamed from: d  reason: collision with root package name */
        public String f8584d;

        /* renamed from: e  reason: collision with root package name */
        public String f8585e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f8586f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f8587g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f8588h;

        /* renamed from: i  reason: collision with root package name */
        public String f8589i;
        public int j;
        public int k;
        public boolean l = true;
        public d m;

        public a(Context context) {
            this.f8581a = context;
        }

        public a a(String str) {
            this.f8585e = str;
            return this;
        }

        public a b(String str) {
            this.f8584d = str;
            return this;
        }

        public a c(String str) {
            this.f8583c = str;
            return this;
        }

        public a d(String str) {
            this.f8582b = str;
            return this;
        }

        public a a(boolean z) {
            this.f8587g = z;
            return this;
        }

        public a b(boolean z) {
            this.f8586f = z;
            return this;
        }

        public a c(boolean z) {
            this.l = z;
            return this;
        }

        public a a(d dVar) {
            this.m = dVar;
            return this;
        }

        public Dialog a() {
            try {
                final Dialog dialog = new Dialog(this.f8581a, this.f8587g ? R.style.dialog : R.style.dialog2);
                dialog.setContentView(this.f8588h ? R.layout.dialog_input : R.layout.dialog_simple);
                dialog.setCancelable(this.f8586f);
                dialog.setCanceledOnTouchOutside(this.f8586f);
                TextView textView = (TextView) dialog.findViewById(R.id.title);
                if (!TextUtils.isEmpty(this.f8582b)) {
                    textView.setText(this.f8582b);
                }
                final EditText editText = (EditText) dialog.findViewById(R.id.content);
                if (!TextUtils.isEmpty(this.f8589i)) {
                    editText.setHint(this.f8589i);
                }
                if (!TextUtils.isEmpty(this.f8583c)) {
                    editText.setText(this.f8583c);
                }
                if (this.j == 1) {
                    editText.setInputType(2);
                } else if (this.j == 2) {
                    editText.setInputType(18);
                } else if (this.j == 3) {
                    editText.setInputType(128);
                }
                if (this.k > 0) {
                    editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.k)});
                }
                TextView textView2 = (TextView) dialog.findViewById(R.id.btn_confirm);
                if (!TextUtils.isEmpty(this.f8584d)) {
                    textView2.setText(this.f8584d);
                }
                TextView textView3 = (TextView) dialog.findViewById(R.id.btn_cancel);
                if (!TextUtils.isEmpty(this.f8585e)) {
                    textView3.setText(this.f8585e);
                }
                ImageView imageView = (ImageView) dialog.findViewById(R.id.img_close);
                if (this.l) {
                    imageView.setVisibility(4);
                } else {
                    imageView.setVisibility(0);
                }
                View.OnClickListener dVar = new View.OnClickListener() { // from class: e.c.a.k.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        p.a.this.a(dialog, editText, view);
                    }
                };
                textView2.setOnClickListener(dVar);
                textView3.setOnClickListener(dVar);
                imageView.setOnClickListener(dVar);
                return dialog;
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }

        public /* synthetic */ void a(Dialog dialog, EditText editText, View view) {
            if (view.getId() == R.id.btn_confirm) {
                d dVar = this.m;
                if (dVar == null) {
                    dialog.dismiss();
                } else if (this.f8588h) {
                    dVar.a(dialog, editText.getText().toString());
                } else {
                    dialog.dismiss();
                    this.m.a(dialog, "");
                }
            } else if (view.getId() == R.id.btn_cancel) {
                dialog.dismiss();
                d dVar2 = this.m;
                if (dVar2 instanceof b) {
                    ((b) dVar2).b();
                }
            } else if (view.getId() == R.id.img_close) {
                dialog.dismiss();
                d dVar3 = this.m;
                if (dVar3 instanceof c) {
                    ((c) dVar3).a();
                }
            }
        }
    }

    /* compiled from: DialogUtil.java */
    /* loaded from: classes.dex */
    public interface b extends d {
        void b();
    }

    /* compiled from: DialogUtil.java */
    /* loaded from: classes.dex */
    public interface c extends b {
        void a();
    }

    /* compiled from: DialogUtil.java */
    /* loaded from: classes.dex */
    public interface d {
        void a(Dialog dialog, String str);
    }

    public static Dialog a(Context context) {
        return a(context, "");
    }

    public static Dialog a(Context context, String str) {
        TextView textView;
        Dialog dialog = new Dialog(context, R.style.dialog_style);
        dialog.setContentView(R.layout.dialog_loading);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        if (!TextUtils.isEmpty(str) && (textView = (TextView) dialog.findViewById(R.id.text)) != null) {
            textView.setText(str);
        }
        return dialog;
    }

    public static void a(Context context, Dialog dialog) {
        if (dialog != null && !dialog.isShowing() && !((Activity) context).isFinishing()) {
            dialog.show();
        }
    }

    public static void a(Dialog dialog) {
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
    }

    public static void a(Context context, String str, d dVar) {
        a(context, str, true, dVar);
    }

    public static void a(Context context, String str, boolean z, d dVar) {
        a(context, (String) null, str, z, dVar);
    }

    public static void a(Context context, String str, String str2, String str3, d dVar) {
        a(context, str, str2, str3, false, false, dVar);
    }

    public static void a(Context context, String str, String str2, String str3, boolean z, boolean z2, d dVar) {
        a(context, "", str, str2, str3, z, z2, dVar);
    }

    public static void a(Context context, String str, String str2, boolean z, d dVar) {
        try {
            a aVar = new a(context);
            aVar.d(str);
            aVar.c(str2);
            aVar.b(z);
            aVar.a(dVar);
            aVar.a(true);
            aVar.a().show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void a(Context context, String str, String str2, String str3, String str4, boolean z, boolean z2, d dVar) {
        try {
            a aVar = new a(context);
            aVar.d(str);
            aVar.c(str2);
            aVar.a(str3);
            aVar.b(str4);
            aVar.c(z);
            aVar.b(z2);
            aVar.a(dVar);
            aVar.a(true);
            aVar.a().show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
