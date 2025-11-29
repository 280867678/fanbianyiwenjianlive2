package tencent.p302j;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;

/* renamed from: tencent.j.c */
/* loaded from: classes.dex */
public class AlertDialog extends AppCompatDialog implements DialogInterface {

    /* renamed from: c */
    public final AlertController f11004c = new AlertController(getContext(), this, getWindow());

    /* compiled from: AlertDialog.java */
    /* renamed from: tencent.j.c$a */
    /* loaded from: classes.dex */
    public static class C2499a {

        /* renamed from: a */
        public final AlertController.C0021b f11005a;

        /* renamed from: b */
        public final int f11006b;

        public C2499a(Context context) {
            this(context, AlertDialog.m8059e(context, 0));
        }

        public AlertDialog create() {
            int i;
            AlertDialog cVar = new AlertDialog(this.f11005a.f105a, this.f11006b);
            AlertController.C0021b bVar = this.f11005a;
            AlertController alertController = cVar.f11004c;
            View view = bVar.f109e;
            if (view != null) {
                alertController.f65G = view;
            } else {
                CharSequence charSequence = bVar.f108d;
                if (charSequence != null) {
                    alertController.f81e = charSequence;
                    TextView textView = alertController.f63E;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.f107c;
                if (drawable != null) {
                    alertController.f61C = drawable;
                    alertController.f60B = 0;
                    ImageView imageView = alertController.f62D;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.f62D.setImageDrawable(drawable);
                    }
                }
            }
            CharSequence charSequence2 = bVar.f110f;
            if (charSequence2 != null) {
                alertController.m12543d(-1, charSequence2, bVar.f111g, null, null);
            }
            CharSequence charSequence3 = bVar.f112h;
            if (charSequence3 != null) {
                alertController.m12543d(-2, charSequence3, bVar.f113i, null, null);
            }
            if (bVar.f115k != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.f106b.inflate(alertController.f70L, (ViewGroup) null);
                if (bVar.f118n) {
                    i = alertController.f72N;
                } else {
                    i = alertController.f73O;
                }
                ListAdapter listAdapter = bVar.f115k;
                if (listAdapter == null) {
                    listAdapter = new AlertController.C0023d(bVar.f105a, i, 16908308, null);
                }
                alertController.f66H = listAdapter;
                alertController.f67I = bVar.f119o;
                if (bVar.f116l != null) {
                    recycleListView.setOnItemClickListener(new AlertController(bVar, alertController));
                }
                if (bVar.f118n) {
                    recycleListView.setChoiceMode(1);
                }
                alertController.f83g = recycleListView;
            }
            View view2 = bVar.f117m;
            if (view2 != null) {
                alertController.f84h = view2;
                alertController.f85i = 0;
                alertController.f90n = false;
            }
            Objects.requireNonNull(this.f11005a);
            cVar.setCancelable(true);
            Objects.requireNonNull(this.f11005a);
            cVar.setCanceledOnTouchOutside(true);
            Objects.requireNonNull(this.f11005a);
            cVar.setOnCancelListener(null);
            Objects.requireNonNull(this.f11005a);
            cVar.setOnDismissListener(null);
            DialogInterface.OnKeyListener onKeyListener = this.f11005a.f114j;
            if (onKeyListener != null) {
                cVar.setOnKeyListener(onKeyListener);
            }
            return cVar;
        }

        public Context getContext() {
            return this.f11005a.f105a;
        }

        public C2499a setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0021b bVar = this.f11005a;
            bVar.f112h = bVar.f105a.getText(i);
            this.f11005a.f113i = onClickListener;
            return this;
        }

        public C2499a setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0021b bVar = this.f11005a;
            bVar.f110f = bVar.f105a.getText(i);
            this.f11005a.f111g = onClickListener;
            return this;
        }

        public C2499a setTitle(CharSequence charSequence) {
            this.f11005a.f108d = charSequence;
            return this;
        }

        public C2499a setView(View view) {
            this.f11005a.f117m = view;
            return this;
        }

        public C2499a(Context context, int i) {
            this.f11005a = new AlertController.C0021b(new ContextThemeWrapper(context, AlertDialog.m8059e(context, i)));
            this.f11006b = i;
        }
    }

    public AlertDialog(Context context, int i) {
        super(context, m8059e(context, i));
    }

    /* renamed from: e */
    public static int m8059e(Context context, int i) {
        if (((i >>> 24) & NeuQuant.maxnetpos) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // tencent.p302j.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        boolean z;
        View view;
        ListAdapter listAdapter;
        View findViewById;
        super.onCreate(bundle);
        AlertController alertController = this.f11004c;
        if (alertController.f69K == 0) {
            i = alertController.f68J;
        } else {
            i = alertController.f68J;
        }
        alertController.f78b.setContentView(i);
        View findViewById2 = alertController.f79c.findViewById(R.id.parentPanel);
        View findViewById3 = findViewById2.findViewById(R.id.topPanel);
        View findViewById4 = findViewById2.findViewById(R.id.contentPanel);
        View findViewById5 = findViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(R.id.customPanel);
        View view2 = alertController.f84h;
        int i2 = 0;
        if (view2 == null) {
            view2 = alertController.f85i != 0 ? LayoutInflater.from(alertController.f77a).inflate(alertController.f85i, viewGroup, false) : null;
        }
        boolean z2 = view2 != null;
        if (!z2 || !AlertController.m12546a(view2)) {
            alertController.f79c.setFlags(131072, 131072);
        }
        if (z2) {
            FrameLayout frameLayout = (FrameLayout) alertController.f79c.findViewById(R.id.custom);
            frameLayout.addView(view2, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.f90n) {
                frameLayout.setPadding(alertController.f86j, alertController.f87k, alertController.f88l, alertController.f89m);
            }
            if (alertController.f83g != null) {
                ((LinearLayout.LayoutParams) ((LinearLayoutCompat.C0055a) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(R.id.topPanel);
        View findViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup c = alertController.m12544c(findViewById6, findViewById3);
        ViewGroup c2 = alertController.m12544c(findViewById7, findViewById4);
        ViewGroup c3 = alertController.m12544c(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) alertController.f79c.findViewById(R.id.scrollView);
        alertController.f59A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        alertController.f59A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) c2.findViewById(16908299);
        alertController.f64F = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.f82f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.f59A.removeView(alertController.f64F);
                if (alertController.f83g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.f59A.getParent();
                    int indexOfChild = viewGroup2.indexOfChild(alertController.f59A);
                    viewGroup2.removeViewAt(indexOfChild);
                    viewGroup2.addView(alertController.f83g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    c2.setVisibility(8);
                }
            }
        }
        Button button = (Button) c3.findViewById(16908313);
        alertController.f91o = button;
        button.setOnClickListener(alertController.f76R);
        if (!TextUtils.isEmpty(alertController.f92p) || alertController.f94r != null) {
            alertController.f91o.setText(alertController.f92p);
            Drawable drawable = alertController.f94r;
            if (drawable != null) {
                int i3 = alertController.f80d;
                drawable.setBounds(0, 0, i3, i3);
                alertController.f91o.setCompoundDrawables(alertController.f94r, null, null, null);
            }
            alertController.f91o.setVisibility(0);
            z = true;
        } else {
            alertController.f91o.setVisibility(8);
            z = false;
        }
        Button button2 = (Button) c3.findViewById(16908314);
        alertController.f95s = button2;
        button2.setOnClickListener(alertController.f76R);
        if (!TextUtils.isEmpty(alertController.f96t) || alertController.f98v != null) {
            alertController.f95s.setText(alertController.f96t);
            Drawable drawable2 = alertController.f98v;
            if (drawable2 != null) {
                int i4 = alertController.f80d;
                drawable2.setBounds(0, 0, i4, i4);
                alertController.f95s.setCompoundDrawables(alertController.f98v, null, null, null);
            }
            alertController.f95s.setVisibility(0);
            z |= true;
        } else {
            alertController.f95s.setVisibility(8);
        }
        Button button3 = (Button) c3.findViewById(16908315);
        alertController.f99w = button3;
        button3.setOnClickListener(alertController.f76R);
        if (!TextUtils.isEmpty(alertController.f100x) || alertController.f102z != null) {
            alertController.f99w.setText(alertController.f100x);
            Drawable drawable3 = alertController.f102z;
            if (drawable3 != null) {
                int i5 = alertController.f80d;
                drawable3.setBounds(0, 0, i5, i5);
                view = null;
                alertController.f99w.setCompoundDrawables(alertController.f102z, null, null, null);
            } else {
                view = null;
            }
            alertController.f99w.setVisibility(0);
            z |= true;
        } else {
            alertController.f99w.setVisibility(8);
            view = null;
        }
        Context context = alertController.f77a;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (z) {
                alertController.m12545b(alertController.f91o);
            } else if (z) {
                alertController.m12545b(alertController.f95s);
            } else if (z) {
                alertController.m12545b(alertController.f99w);
            }
        }
        if (!(z)) {
            c3.setVisibility(8);
        }
        if (alertController.f65G != null) {
            c.addView(alertController.f65G, 0, new ViewGroup.LayoutParams(-1, -2));
            alertController.f79c.findViewById(R.id.title_template).setVisibility(8);
        } else {
            alertController.f62D = (ImageView) alertController.f79c.findViewById(16908294);
            if (!(!TextUtils.isEmpty(alertController.f81e)) || !alertController.f74P) {
                alertController.f79c.findViewById(R.id.title_template).setVisibility(8);
                alertController.f62D.setVisibility(8);
                c.setVisibility(8);
            } else {
                TextView textView2 = (TextView) alertController.f79c.findViewById(R.id.alertTitle);
                alertController.f63E = textView2;
                textView2.setText(alertController.f81e);
                int i6 = alertController.f60B;
                if (i6 != 0) {
                    alertController.f62D.setImageResource(i6);
                } else {
                    Drawable drawable4 = alertController.f61C;
                    if (drawable4 != null) {
                        alertController.f62D.setImageDrawable(drawable4);
                    } else {
                        alertController.f63E.setPadding(alertController.f62D.getPaddingLeft(), alertController.f62D.getPaddingTop(), alertController.f62D.getPaddingRight(), alertController.f62D.getPaddingBottom());
                        alertController.f62D.setVisibility(8);
                    }
                }
            }
        }
        boolean z3 = viewGroup.getVisibility() != 8;
        int i7 = (c == null || c.getVisibility() == 8) ? 0 : 1;
        boolean z4 = c3.getVisibility() != 8;
        if (!z4 && (findViewById = c2.findViewById(R.id.textSpacerNoButtons)) != null) {
            findViewById.setVisibility(0);
        }
        if (i7 != 0) {
            NestedScrollView nestedScrollView2 = alertController.f59A;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View findViewById9 = (alertController.f82f == null && alertController.f83g == null) ? view : c.findViewById(R.id.titleDividerNoCustom);
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        } else {
            View findViewById10 = c2.findViewById(R.id.textSpacerNoTitle);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        }
        ListView listView = alertController.f83g;
        if (listView instanceof AlertController.RecycleListView) {
            AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) listView;
            Objects.requireNonNull(recycleListView);
            if (!z4 || i7 == 0) {
                recycleListView.setPadding(recycleListView.getPaddingLeft(), i7 != 0 ? recycleListView.getPaddingTop() : recycleListView.f103a, recycleListView.getPaddingRight(), z4 ? recycleListView.getPaddingBottom() : recycleListView.f104b);
            }
        }
        if (!z3) {
            View view3 = alertController.f83g;
            if (view3 == null) {
                view3 = alertController.f59A;
            }
            if (view3 != null) {
                if (z4) {
                    i2 = 2;
                }
                View findViewById11 = alertController.f79c.findViewById(R.id.scrollIndicatorUp);
                View findViewById12 = alertController.f79c.findViewById(R.id.scrollIndicatorDown);
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                view3.setScrollIndicators(i7 | i2, 3);
                if (findViewById11 != null) {
                    c2.removeView(findViewById11);
                }
                if (findViewById12 != null) {
                    c2.removeView(findViewById12);
                }
            }
        }
        ListView listView2 = alertController.f83g;
        if (listView2 != null && (listAdapter = alertController.f66H) != null) {
            listView2.setAdapter(listAdapter);
            int i8 = alertController.f67I;
            if (i8 > -1) {
                listView2.setItemChecked(i8, true);
                listView2.setSelection(i8);
            }
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f11004c.f59A;
        if (nestedScrollView != null && nestedScrollView.m12311l(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f11004c.f59A;
        if (nestedScrollView != null && nestedScrollView.m12311l(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // tencent.p302j.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f11004c;
        alertController.f81e = charSequence;
        TextView textView = alertController.f63E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
