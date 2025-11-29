package com.hex.wanshiwu.ui;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import com.aiyouni.sdd67.R;

/* renamed from: com.hex.wanshiwu.ui.CommonNavBar */
/* loaded from: classes2.dex */
public class CommonNavBar extends RelativeLayout {

    /* renamed from: a */
    public View f28711a;

    /* renamed from: b */
    public ImageView f28712b;

    /* renamed from: c */
    public TextView f28713c;

    /* renamed from: d */
    public ImageView f28714d;

    /* renamed from: e */
    public TextView f28715e;

    /* renamed from: f */
    public ImageView f28716f;

    /* renamed from: g */
    public LinearLayout f28717g;

    /* renamed from: h */
    public Activity f28718h;

    /* renamed from: i */
    public RelativeLayout f28719i;

    /* renamed from: j */
    public OnNavBarClicked f28720j;

    /* renamed from: com.hex.wanshiwu.ui.CommonNavBar$OnNavBarClicked */
    /* loaded from: classes2.dex */
    public interface OnNavBarClicked {
        /* renamed from: a */
        void mo14731a();

        /* renamed from: b */
        void mo14730b();
    }

    public CommonNavBar(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14736a(Context context) {
        this.f28711a = LayoutInflater.from(context).inflate(R.layout.layout_common_nav_bar, (ViewGroup) this, false);
        this.f28713c = (TextView) this.f28711a.findViewById(R.id.txt_title);
        this.f28714d = (ImageView) this.f28711a.findViewById(R.id.img_right);
        this.f28715e = (TextView) this.f28711a.findViewById(R.id.txt_right);
        this.f28716f = (ImageView) this.f28711a.findViewById(R.id.img_left);
        this.f28717g = (LinearLayout) this.f28711a.findViewById(R.id.LinearLayoutimg_back);
        this.f28719i = (RelativeLayout) this.f28711a.findViewById(R.id.linelayout_head);
        this.f28715e.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.f.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonNavBar.this.m14735a(view);
            }
        });
        this.f28714d.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.f.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonNavBar.this.m14734b(view);
            }
        });
        this.f28712b = (ImageView) this.f28711a.findViewById(R.id.img_back);
        this.f28712b.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.f.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonNavBar.this.m14733c(view);
            }
        });
        this.f28717g.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.f.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonNavBar.this.m14732d(view);
            }
        });
        setGravity(16);
        addView(this.f28711a);
    }

    /* renamed from: b */
    public /* synthetic */ void m14734b(View view) {
        OnNavBarClicked onNavBarClicked = this.f28720j;
        if (onNavBarClicked != null) {
            onNavBarClicked.mo14730b();
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m14733c(View view) {
        OnNavBarClicked onNavBarClicked = this.f28720j;
        if (onNavBarClicked != null) {
            onNavBarClicked.mo14731a();
            return;
        }
        Activity activity = this.f28718h;
        if (activity != null) {
            activity.finish();
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m14732d(View view) {
        OnNavBarClicked onNavBarClicked = this.f28720j;
        if (onNavBarClicked != null) {
            onNavBarClicked.mo14731a();
            return;
        }
        Activity activity = this.f28718h;
        if (activity != null) {
            activity.finish();
        }
    }

    public void setOnNavbarClickListener(OnNavBarClicked onNavBarClicked) {
        this.f28720j = onNavBarClicked;
    }

    public void setTitle(@NonNull String str) {
        TextView textView = this.f28713c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setbg(int i) {
        RelativeLayout relativeLayout = this.f28719i;
        if (relativeLayout != null) {
            relativeLayout.setBackground(getResources().getDrawable(i));
            if (R.drawable.background_gradient == i) {
                this.f28713c.setTextColor(getContext().getResources().getColor(R.color.white));
                this.f28712b.setImageResource(R.drawable.icon_fanhui2);
            }
        }
    }

    public CommonNavBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14736a(context);
    }

    public void setTitle(@StringRes final int i) {
        TextView textView = this.f28713c;
        if (textView != null) {
            textView.post(new Runnable() { // from class: c.c.a.f.d
                @Override // java.lang.Runnable
                public final void run() {
                    CommonNavBar.this.m14737a(i);
                }
            });
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m14735a(View view) {
        OnNavBarClicked onNavBarClicked = this.f28720j;
        if (onNavBarClicked != null) {
            onNavBarClicked.mo14730b();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m14737a(@StringRes int i) {
        this.f28713c.setText(i);
    }
}
