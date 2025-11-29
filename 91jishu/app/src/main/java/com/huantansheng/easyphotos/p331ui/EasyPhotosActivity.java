package com.huantansheng.easyphotos.p331ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Fragment;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AbstractC0061a;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.C0464b;
import androidx.recyclerview.widget.AbstractC0772s;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p331ui.p332a.C5179a;
import com.huantansheng.easyphotos.p331ui.p332a.C5183b;
import com.huantansheng.easyphotos.p331ui.widget.PressedTextView;
import com.just.agentweb.AgentWebPermissions;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import p063c.p219j.p220a.C3104b;
import p063c.p219j.p220a.C3105c;
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3109g;
import p063c.p219j.p220a.C3110h;
import p063c.p219j.p220a.C3112j;
import p063c.p219j.p220a.p224n.p225a.AbstractC3117a;
import p063c.p219j.p220a.p224n.p226b.C3119a;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;
import p063c.p219j.p220a.p231o.C3131a;
import p063c.p219j.p220a.p232p.C3132a;
import p063c.p219j.p220a.p233q.p234a.C3133a;
import p063c.p219j.p220a.p233q.p235b.C3134a;
import p063c.p219j.p220a.p233q.p236c.C3135a;
import p063c.p219j.p220a.p233q.p237d.C3144a;
import p063c.p219j.p220a.p233q.p237d.C3145b;
import p063c.p219j.p220a.p233q.p238e.C3146a;
import p063c.p219j.p220a.p233q.p239f.C3148a;
import p063c.p219j.p220a.p233q.p240g.C3150b;
import p063c.p219j.p220a.p233q.p241h.C3151a;

/* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity */
/* loaded from: classes.dex */
public class EasyPhotosActivity extends AppCompatActivity implements C5179a.AbstractC5182c, C5183b.AbstractC5188e, AbstractC3117a, View.OnClickListener {

    /* renamed from: A */
    private GridLayoutManager f20025A;

    /* renamed from: B */
    private RecyclerView f20026B;

    /* renamed from: C */
    private C5179a f20027C;

    /* renamed from: D */
    private RelativeLayout f20028D;

    /* renamed from: G */
    private PressedTextView f20029G;

    /* renamed from: H */
    private PressedTextView f20030H;

    /* renamed from: I */
    private PressedTextView f20031I;

    /* renamed from: J */
    private TextView f20032J;

    /* renamed from: K */
    private AnimatorSet f20033K;

    /* renamed from: L */
    private AnimatorSet f20034L;

    /* renamed from: N */
    private ImageView f20036N;

    /* renamed from: O */
    private TextView f20037O;

    /* renamed from: P */
    private LinearLayout f20038P;

    /* renamed from: Q */
    private RelativeLayout f20039Q;

    /* renamed from: R */
    private TextView f20040R;

    /* renamed from: S */
    private View f20041S;

    /* renamed from: t */
    private File f20043t;

    /* renamed from: u */
    private C3119a f20044u;

    /* renamed from: y */
    private RecyclerView f20048y;

    /* renamed from: z */
    private C5183b f20049z;

    /* renamed from: v */
    private ArrayList<Object> f20045v = new ArrayList<>();

    /* renamed from: w */
    private ArrayList<Object> f20046w = new ArrayList<>();

    /* renamed from: x */
    private ArrayList<C3124c> f20047x = new ArrayList<>();

    /* renamed from: M */
    private int f20035M = 0;

    /* renamed from: T */
    private Uri f20042T = null;

    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$a */
    /* loaded from: classes.dex */
    public class C5154a implements C3119a.AbstractC3121b {

        /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$a$a */
        /* loaded from: classes.dex */
        class RunnableC5155a implements Runnable {
            RunnableC5155a() {
                C5154a.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                EasyPhotosActivity.this.m8065U0();
            }
        }

        C5154a() {
            EasyPhotosActivity.this = r1;
        }

        @Override // p063c.p219j.p220a.p224n.p226b.C3119a.AbstractC3121b
        /* renamed from: a */
        public void mo8048a() {
            EasyPhotosActivity.this.runOnUiThread(new RunnableC5155a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$b */
    /* loaded from: classes.dex */
    public class C5156b implements C3146a.AbstractC3147a {

        /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$b$a */
        /* loaded from: classes.dex */
        class View$OnClickListenerC5157a implements View.OnClickListener {
            View$OnClickListenerC5157a() {
                C5156b.this = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EasyPhotosActivity easyPhotosActivity = EasyPhotosActivity.this;
                if (C3146a.m14981a(easyPhotosActivity, easyPhotosActivity.m8076J0())) {
                    EasyPhotosActivity.this.m8074L0();
                }
            }
        }

        /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$b$b */
        /* loaded from: classes.dex */
        class View$OnClickListenerC5158b implements View.OnClickListener {
            View$OnClickListenerC5158b() {
                C5156b.this = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EasyPhotosActivity easyPhotosActivity = EasyPhotosActivity.this;
                C3148a.m14977a(easyPhotosActivity, easyPhotosActivity.getPackageName());
            }
        }

        C5156b() {
            EasyPhotosActivity.this = r1;
        }

        @Override // p063c.p219j.p220a.p233q.p238e.C3146a.AbstractC3147a
        /* renamed from: a */
        public void mo7982a() {
            EasyPhotosActivity.this.m8074L0();
        }

        @Override // p063c.p219j.p220a.p233q.p238e.C3146a.AbstractC3147a
        /* renamed from: b */
        public void mo7981b() {
            EasyPhotosActivity.this.f20040R.setText(C3112j.f12980g);
            EasyPhotosActivity.this.f20039Q.setOnClickListener(new View$OnClickListenerC5158b());
        }

        @Override // p063c.p219j.p220a.p233q.p238e.C3146a.AbstractC3147a
        /* renamed from: c */
        public void mo7980c() {
            EasyPhotosActivity.this.f20040R.setText(C3112j.f12979f);
            EasyPhotosActivity.this.f20039Q.setOnClickListener(new View$OnClickListenerC5157a());
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$c */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5159c implements View.OnClickListener {
        View$OnClickListenerC5159c() {
            EasyPhotosActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EasyPhotosActivity easyPhotosActivity = EasyPhotosActivity.this;
            C3148a.m14977a(easyPhotosActivity, easyPhotosActivity.getPackageName());
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$d */
    /* loaded from: classes.dex */
    public class C5160d extends GridLayoutManager.AbstractC0659c {
        C5160d() {
            EasyPhotosActivity.this = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0659c
        public int getSpanSize(int i) {
            if (i == 0) {
                return EasyPhotosActivity.this.f20025A.m23885h3();
            }
            return 1;
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$e */
    /* loaded from: classes.dex */
    public class C5161e extends AnimatorListenerAdapter {
        C5161e() {
            EasyPhotosActivity.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            EasyPhotosActivity.this.f20028D.setVisibility(8);
        }
    }

    /* renamed from: D0 */
    private void m8082D0() {
        if (Build.VERSION.SDK_INT >= 23) {
            int statusBarColor = getWindow().getStatusBarColor();
            if (statusBarColor == 0) {
                statusBarColor = C0464b.m24647b(this, C3105c.f12857a);
            }
            if (!C3133a.m14995a(statusBarColor)) {
                return;
            }
            C3150b.m14970a().m14963h(this, true);
        }
    }

    /* renamed from: E0 */
    private void m8081E0(C3124c c3124c) {
        Integer num;
        C3145b.m14982b(this, c3124c.f13095c);
        c3124c.f13103k = C3132a.f13130o;
        this.f20044u.f13081b.m15028e(this.f20044u.m15038c(this)).m15026a(0, c3124c);
        String absolutePath = new File(c3124c.f13095c).getParentFile().getAbsolutePath();
        String m14993a = C3134a.m14993a(absolutePath);
        this.f20044u.f13081b.m15031b(m14993a, absolutePath, c3124c.f13095c, c3124c.f13093a);
        this.f20044u.f13081b.m15028e(m14993a).m15026a(0, c3124c);
        this.f20046w.clear();
        this.f20046w.addAll(this.f20044u.m15039b());
        if (C3132a.m15000b()) {
            int i = 2;
            if (this.f20046w.size() < 3) {
                i = this.f20046w.size() - 1;
            }
            this.f20046w.add(i, C3132a.f13123h);
        }
        this.f20027C.notifyDataSetChanged();
        if (C3132a.f13119d == 1) {
            C3131a.m15014b();
        } else if (C3131a.m15013c() >= C3132a.f13119d) {
            num = null;
            mo7948m(num);
            this.f20026B.m23719l1(0);
            this.f20027C.m7962f(0);
            m8058b1();
        }
        num = Integer.valueOf(C3131a.m15015a(c3124c));
        mo7948m(num);
        this.f20026B.m23719l1(0);
        this.f20027C.m7962f(0);
        m8058b1();
    }

    /* renamed from: G0 */
    private void m8079G0() {
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        if (externalStoragePublicDirectory == null) {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            StringBuilder sb = new StringBuilder();
            String str = File.separator;
            sb.append(str);
            sb.append("DCIM");
            sb.append(str);
            sb.append(AgentWebPermissions.ACTION_CAMERA);
            sb.append(str);
            externalStoragePublicDirectory = new File(externalStorageDirectory, sb.toString());
        }
        if ((!externalStoragePublicDirectory.exists() || !externalStoragePublicDirectory.isDirectory()) && !externalStoragePublicDirectory.mkdirs() && (((externalStoragePublicDirectory = getExternalFilesDir(null)) == null || !externalStoragePublicDirectory.exists()) && ((externalStoragePublicDirectory = getFilesDir()) == null || !externalStoragePublicDirectory.exists()))) {
            StringBuilder sb2 = new StringBuilder();
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append("data");
            sb2.append(str2);
            sb2.append("data");
            sb2.append(str2);
            sb2.append(getPackageName());
            sb2.append(str2);
            sb2.append("cache");
            sb2.append(str2);
            File file = new File(sb2.toString());
            if (!file.exists()) {
                file.mkdirs();
            }
            externalStoragePublicDirectory = file;
        }
        try {
            this.f20043t = File.createTempFile("IMG", ".jpg", externalStoragePublicDirectory);
        } catch (IOException e) {
            e.printStackTrace();
            this.f20043t = null;
        }
    }

    /* renamed from: H0 */
    private Uri m8078H0() {
        ContentResolver contentResolver;
        Uri uri;
        ContentValues contentValues;
        if (Environment.getExternalStorageState().equals("mounted")) {
            contentResolver = getContentResolver();
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            contentValues = new ContentValues();
        } else {
            contentResolver = getContentResolver();
            uri = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
            contentValues = new ContentValues();
        }
        return contentResolver.insert(uri, contentValues);
    }

    /* renamed from: I0 */
    private void m8077I0() {
        Iterator<C3124c> it = C3131a.f13114a.iterator();
        while (it.hasNext()) {
            C3124c next = it.next();
            try {
                if (next.f13097e == 0 || next.f13098f == 0) {
                    C3135a.m14991b(this, next);
                }
                if (C3135a.m14989d(this, next).booleanValue()) {
                    int i = next.f13097e;
                    next.f13097e = next.f13098f;
                    next.f13098f = i;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        Intent intent = new Intent();
        C3131a.m15005k();
        this.f20047x.addAll(C3131a.f13114a);
        intent.putParcelableArrayListExtra("keyOfEasyPhotosResult", this.f20047x);
        intent.putExtra("keyOfEasyPhotosResultSelectedOriginal", C3132a.f13130o);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: K0 */
    private C3124c m8075K0(Uri uri) {
        Cursor query = getContentResolver().query(uri, null, null, null, null);
        C3124c c3124c = null;
        if (query == null) {
            return null;
        }
        if (query.moveToFirst()) {
            String string = query.getString(query.getColumnIndex("_data"));
            String string2 = query.getString(query.getColumnIndex("_display_name"));
            long j = query.getLong(query.getColumnIndex("date_modified"));
            String string3 = query.getString(query.getColumnIndex("mime_type"));
            c3124c = new C3124c(string2, uri, string, j, query.getInt(query.getColumnIndex("width")), query.getInt(query.getColumnIndex("height")), query.getLong(query.getColumnIndex("_size")), 0L, string3);
        }
        query.close();
        return c3124c;
    }

    /* renamed from: L0 */
    public void m8074L0() {
        this.f20039Q.setVisibility(8);
        if (C3132a.f13134s) {
            m8069Q0(11);
            return;
        }
        C5154a c5154a = new C5154a();
        C3119a m15036e = C3119a.m15036e();
        this.f20044u = m15036e;
        m15036e.m15034g(this, c5154a);
    }

    /* renamed from: M0 */
    private void m8073M0() {
        AbstractC0061a m26448n0 = m26448n0();
        if (m26448n0 != null) {
            m26448n0.mo26245l();
        }
    }

    /* renamed from: N0 */
    private void m8072N0() {
        this.f20026B = (RecyclerView) findViewById(C3108f.f12907a0);
        this.f20046w.clear();
        this.f20046w.addAll(this.f20044u.m15039b());
        if (C3132a.m15000b()) {
            int i = 2;
            if (this.f20046w.size() < 3) {
                i = this.f20046w.size() - 1;
            }
            this.f20046w.add(i, C3132a.f13123h);
        }
        this.f20027C = new C5179a(this, this.f20046w, 0, this);
        this.f20026B.setLayoutManager(new LinearLayoutManager(this));
        this.f20026B.setAdapter(this.f20027C);
    }

    /* renamed from: O0 */
    private void m8071O0() {
        this.f20041S = findViewById(C3108f.f12891L);
        this.f20039Q = (RelativeLayout) findViewById(C3108f.f12904Y);
        this.f20040R = (TextView) findViewById(C3108f.f12933n0);
        this.f20028D = (RelativeLayout) findViewById(C3108f.f12905Z);
        this.f20037O = (TextView) findViewById(C3108f.f12947u0);
        if (C3132a.m14996f()) {
            this.f20037O.setText(C3112j.f12992s);
        }
        findViewById(C3108f.f12885F).setVisibility((C3132a.f13135t || C3132a.f13139x || C3132a.f13127l) ? 0 : 8);
        m8060Z0(C3108f.f12926k);
    }

    /* renamed from: P0 */
    private void m8070P0() {
        if (this.f20044u.m15039b().isEmpty()) {
            Toast.makeText(this, C3112j.f12978e, 1).show();
            if (C3132a.f13132q) {
                m8069Q0(11);
                return;
            } else {
                finish();
                return;
            }
        }
        C3104b.m15045g(this);
        if (C3132a.m14999c()) {
            findViewById(C3108f.f12898S).setVisibility(8);
        }
        this.f20036N = (ImageView) findViewById(C3108f.f12914e);
        if (C3132a.f13132q && C3132a.m14998d()) {
            this.f20036N.setVisibility(0);
        }
        if (!C3132a.f13135t) {
            findViewById(C3108f.f12937p0).setVisibility(8);
        }
        this.f20038P = (LinearLayout) findViewById(C3108f.f12894O);
        int integer = getResources().getInteger(C3109g.f12955a);
        PressedTextView pressedTextView = (PressedTextView) findViewById(C3108f.f12915e0);
        this.f20029G = pressedTextView;
        pressedTextView.setText(this.f20044u.m15039b().get(0).f13088a);
        this.f20030H = (PressedTextView) findViewById(C3108f.f12925j0);
        RecyclerView recyclerView = (RecyclerView) findViewById(C3108f.f12909b0);
        this.f20048y = recyclerView;
        ((AbstractC0772s) recyclerView.getItemAnimator()).m23102Q(false);
        this.f20045v.clear();
        this.f20045v.addAll(this.f20044u.m15037d(0));
        if (C3132a.m14999c()) {
            this.f20045v.add(0, C3132a.f13122g);
        }
        if (C3132a.f13132q && !C3132a.m14998d()) {
            this.f20045v.add(C3132a.m14999c() ? 1 : 0, null);
        }
        this.f20049z = new C5183b(this, this.f20045v, this);
        this.f20025A = new GridLayoutManager(this, integer);
        if (C3132a.m14999c()) {
            this.f20025A.m23876q3(new C5160d());
        }
        this.f20048y.setLayoutManager(this.f20025A);
        this.f20048y.setAdapter(this.f20049z);
        TextView textView = (TextView) findViewById(C3108f.f12931m0);
        this.f20032J = textView;
        if (C3132a.f13127l) {
            m8062X0();
        } else {
            textView.setVisibility(8);
        }
        this.f20031I = (PressedTextView) findViewById(C3108f.f12935o0);
        m8072N0();
        m8058b1();
        m8060Z0(C3108f.f12924j, C3108f.f12923i0, C3108f.f12885F, C3108f.f12937p0);
        m8059a1(this.f20029G, this.f20028D, this.f20030H, this.f20032J, this.f20031I, this.f20036N);
    }

    /* renamed from: Q0 */
    private void m8069Q0(int i) {
        if (!TextUtils.isEmpty(C3132a.f13131p)) {
            if (m8080F0()) {
                m8053g1(i);
                return;
            }
            this.f20039Q.setVisibility(0);
            this.f20040R.setText(C3112j.f12980g);
            this.f20039Q.setOnClickListener(new View$OnClickListenerC5159c());
            return;
        }
        throw new RuntimeException("AlbumBuilder : 请执行 setFileProviderAuthority()方法");
    }

    /* renamed from: R0 */
    private void m8068R0() {
        m8067S0();
        m8066T0();
    }

    /* renamed from: S0 */
    private void m8067S0() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20026B, "translationY", 0.0f, this.f20041S.getTop());
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20028D, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20033K = animatorSet;
        animatorSet.addListener(new C5161e());
        this.f20033K.setInterpolator(new AccelerateInterpolator());
        this.f20033K.play(ofFloat).with(ofFloat2);
    }

    /* renamed from: T0 */
    private void m8066T0() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20026B, "translationY", this.f20041S.getTop(), 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20028D, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20034L = animatorSet;
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f20034L.play(ofFloat).with(ofFloat2);
    }

    /* renamed from: U0 */
    public void m8065U0() {
        m8070P0();
    }

    /* renamed from: V0 */
    private void m8064V0() {
        File file = new File(this.f20043t.getParentFile(), String.format("IMG_%s.jpg", new SimpleDateFormat("yyyyMMdd_HH_mm_ss", Locale.getDefault()).format(new Date())));
        if (!file.exists() && this.f20043t.renameTo(file)) {
            this.f20043t = file;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.f20043t.getAbsolutePath(), options);
        C3145b.m14983a(this, this.f20043t);
        if (!C3132a.f13134s && !this.f20044u.m15039b().isEmpty()) {
            m8081E0(new C3124c(this.f20043t.getName(), C3151a.m14954c(this, this.f20043t), this.f20043t.getAbsolutePath(), this.f20043t.lastModified() / 1000, options.outWidth, options.outHeight, this.f20043t.length(), C3144a.m14984b(this.f20043t.getAbsolutePath()), options.outMimeType));
            return;
        }
        Intent intent = new Intent();
        C3124c c3124c = new C3124c(this.f20043t.getName(), C3151a.m14954c(this, this.f20043t), this.f20043t.getAbsolutePath(), this.f20043t.lastModified() / 1000, options.outWidth, options.outHeight, this.f20043t.length(), C3144a.m14984b(this.f20043t.getAbsolutePath()), options.outMimeType);
        c3124c.f13103k = C3132a.f13130o;
        this.f20047x.add(c3124c);
        intent.putParcelableArrayListExtra("keyOfEasyPhotosResult", this.f20047x);
        intent.putExtra("keyOfEasyPhotosResultSelectedOriginal", C3132a.f13130o);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: W0 */
    private void m8063W0() {
        C3124c m8075K0 = m8075K0(this.f20042T);
        if (m8075K0 == null) {
            Log.e("easyPhotos", "onCameraResultForQ() -》photo = null");
            return;
        }
        C3145b.m14983a(this, new File(m8075K0.f13095c));
        if (!C3132a.f13134s && !this.f20044u.m15039b().isEmpty()) {
            m8081E0(m8075K0);
            return;
        }
        Intent intent = new Intent();
        m8075K0.f13103k = C3132a.f13130o;
        this.f20047x.add(m8075K0);
        intent.putParcelableArrayListExtra("keyOfEasyPhotosResult", this.f20047x);
        intent.putExtra("keyOfEasyPhotosResultSelectedOriginal", C3132a.f13130o);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: X0 */
    private void m8062X0() {
        TextView textView;
        int i;
        if (!C3132a.f13127l) {
            return;
        }
        if (C3132a.f13130o) {
            textView = this.f20032J;
            i = C3105c.f12858b;
        } else if (C3132a.f13128m) {
            textView = this.f20032J;
            i = C3105c.f12859c;
        } else {
            textView = this.f20032J;
            i = C3105c.f12860d;
        }
        textView.setTextColor(C0464b.m24647b(this, i));
    }

    /* renamed from: Z0 */
    private void m8060Z0(int... iArr) {
        for (int i : iArr) {
            findViewById(i).setOnClickListener(this);
        }
    }

    /* renamed from: a1 */
    private void m8059a1(View... viewArr) {
        for (View view : viewArr) {
            view.setOnClickListener(this);
        }
    }

    /* renamed from: b1 */
    private void m8058b1() {
        if (C3131a.m15006j()) {
            if (this.f20030H.getVisibility() == 0) {
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f);
                scaleAnimation.setDuration(200L);
                this.f20030H.startAnimation(scaleAnimation);
            }
            this.f20030H.setVisibility(4);
            this.f20031I.setVisibility(4);
        } else {
            if (4 == this.f20030H.getVisibility()) {
                ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f);
                scaleAnimation2.setDuration(200L);
                this.f20030H.startAnimation(scaleAnimation2);
            }
            this.f20030H.setVisibility(0);
            this.f20031I.setVisibility(0);
        }
        this.f20030H.setText(getString(C3112j.f12982i, new Object[]{Integer.valueOf(C3131a.m15013c()), Integer.valueOf(C3132a.f13119d)}));
    }

    /* renamed from: c1 */
    private void m8057c1(boolean z) {
        AnimatorSet animatorSet;
        if (this.f20034L == null) {
            m8068R0();
        }
        if (z) {
            this.f20028D.setVisibility(0);
            animatorSet = this.f20034L;
        } else {
            animatorSet = this.f20033K;
        }
        animatorSet.start();
    }

    /* renamed from: d1 */
    public static void m8056d1(Activity activity, int i) {
        activity.startActivityForResult(new Intent(activity, EasyPhotosActivity.class), i);
    }

    /* renamed from: e1 */
    public static void m8055e1(Fragment fragment, int i) {
        fragment.startActivityForResult(new Intent(fragment.getActivity(), EasyPhotosActivity.class), i);
    }

    /* renamed from: f1 */
    public static void m8054f1(androidx.fragment.app.Fragment fragment, int i) {
        fragment.startActivityForResult(new Intent(fragment.getContext(), EasyPhotosActivity.class), i);
    }

    /* renamed from: g1 */
    private void m8053g1(int i) {
        int i2;
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) == null) {
            i2 = C3112j.f12977d;
        } else if (Build.VERSION.SDK_INT > 28) {
            Uri m8078H0 = m8078H0();
            this.f20042T = m8078H0;
            intent.putExtra("output", m8078H0);
            intent.addFlags(2);
            startActivityForResult(intent, i);
            return;
        } else {
            m8079G0();
            File file = this.f20043t;
            if (file != null && file.exists()) {
                Parcelable m14954c = C3151a.m14954c(this, this.f20043t);
                intent.addFlags(1);
                intent.putExtra("output", m14954c);
                startActivityForResult(intent, i);
                return;
            }
            i2 = C3112j.f12975b;
        }
        Toast.makeText(this, i2, 0).show();
    }

    /* renamed from: h1 */
    private void m8052h1(int i) {
        this.f20035M = i;
        this.f20045v.clear();
        this.f20045v.addAll(this.f20044u.m15037d(i));
        if (C3132a.m14999c()) {
            this.f20045v.add(0, C3132a.f13122g);
        }
        if (C3132a.f13132q && !C3132a.m14998d()) {
            this.f20045v.add(C3132a.m14999c() ? 1 : 0, null);
        }
        this.f20049z.m7955f();
        this.f20048y.m23719l1(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: F0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m8080F0() {
        Camera camera;
        boolean z;
        try {
            camera = Camera.open();
            try {
                camera.setParameters(camera.getParameters());
                z = true;
            } catch (Exception unused) {
                z = false;
                if (camera != null) {
                }
                return z;
            }
        } catch (Exception unused2) {
            camera = null;
        }
        if (camera != null) {
            try {
                camera.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return z;
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5183b.AbstractC5188e
    /* renamed from: I */
    public void mo7951I() {
        m8058b1();
    }

    /* renamed from: J0 */
    protected String[] m8076J0() {
        return C3132a.f13132q ? Build.VERSION.SDK_INT >= 16 ? new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"} : Build.VERSION.SDK_INT >= 16 ? new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5183b.AbstractC5188e
    /* renamed from: N */
    public void mo7950N() {
        m8069Q0(11);
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5179a.AbstractC5182c
    /* renamed from: Q */
    public void mo7961Q(int i, int i2) {
        m8052h1(i2);
        m8057c1(false);
        this.f20029G.setText(this.f20044u.m15039b().get(i2).f13088a);
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5183b.AbstractC5188e
    /* renamed from: R */
    public void mo7949R(int i, int i2) {
        PreviewActivity.m8027U0(this, this.f20035M, i2);
    }

    /* renamed from: Y0 */
    public void m8061Y0() {
        LinearLayout linearLayout = this.f20038P;
        if (linearLayout == null) {
            return;
        }
        if (linearLayout.getVisibility() == 0) {
            this.f20038P.setVisibility(4);
            if (!C3132a.f13132q || !C3132a.m14998d()) {
                return;
            }
            this.f20036N.setVisibility(0);
            return;
        }
        this.f20038P.setVisibility(0);
        if (!C3132a.f13132q || !C3132a.m14998d()) {
            return;
        }
        this.f20036N.setVisibility(4);
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5183b.AbstractC5188e
    /* renamed from: m */
    public void mo7948m(Integer num) {
        String string;
        if (num == null) {
            Toast.makeText(this, C3132a.m14996f() ? getString(C3112j.f12988o, new Object[]{Integer.valueOf(C3132a.f13119d)}) : C3132a.f13138w ? getString(C3112j.f12986m, new Object[]{Integer.valueOf(C3132a.f13119d)}) : getString(C3112j.f12987n, new Object[]{Integer.valueOf(C3132a.f13119d)}), 0).show();
            return;
        }
        int intValue = num.intValue();
        if (intValue == -2) {
            string = getString(C3112j.f12988o, new Object[]{Integer.valueOf(C3132a.f13121f)});
        } else if (intValue != -1) {
            return;
        } else {
            string = getString(C3112j.f12987n, new Object[]{Integer.valueOf(C3132a.f13120e)});
        }
        Toast.makeText(this, string, 0).show();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 14) {
            if (C3146a.m14981a(this, m8076J0())) {
                m8074L0();
            } else {
                this.f20039Q.setVisibility(0);
            }
        } else if (i2 != -1) {
            if (i2 != 0) {
                return;
            }
            if (11 != i) {
                if (13 != i) {
                    return;
                }
                m8062X0();
                return;
            }
            File file = this.f20043t;
            if (file != null && file.exists()) {
                this.f20043t.delete();
                this.f20043t = null;
            }
            if (!C3132a.f13134s) {
                return;
            }
            finish();
        } else if (11 == i) {
            if (Build.VERSION.SDK_INT > 28) {
                m8063W0();
                return;
            }
            File file2 = this.f20043t;
            if (file2 == null || !file2.exists()) {
                throw new RuntimeException("EasyPhotos拍照保存的图片不存在");
            }
            m8064V0();
        } else if (13 != i) {
            if (16 != i) {
                return;
            }
            m8081E0((C3124c) intent.getParcelableExtra("keyOfEasyPhotosResult"));
        } else if (intent.getBooleanExtra("keyOfPreviewClickDone", false)) {
            m8077I0();
        } else {
            this.f20049z.m7955f();
            m8062X0();
            m8058b1();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        RelativeLayout relativeLayout = this.f20028D;
        if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
            m8057c1(false);
            return;
        }
        LinearLayout linearLayout = this.f20038P;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            m8061Y0();
            return;
        }
        C3119a c3119a = this.f20044u;
        if (c3119a != null) {
            c3119a.m15033h();
        }
        if (C3132a.m14999c()) {
            this.f20049z.m7954g();
        }
        if (C3132a.m15000b()) {
            this.f20027C.m7963e();
        }
        setResult(0);
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        boolean z = true;
        if (C3108f.f12915e0 == id || C3108f.f12924j == id) {
            if (8 != this.f20028D.getVisibility()) {
                z = false;
            }
            m8057c1(z);
        } else if (C3108f.f12905Z == id) {
            m8057c1(false);
        } else if (C3108f.f12926k == id) {
            onBackPressed();
        } else if (C3108f.f12925j0 == id) {
            m8077I0();
        } else {
            if (C3108f.f12923i0 == id) {
                if (C3131a.m15006j()) {
                    m8061Y0();
                    return;
                }
                C3131a.m15004l();
                this.f20049z.m7955f();
                m8058b1();
            } else if (C3108f.f12931m0 == id) {
                if (!C3132a.f13128m) {
                    Toast.makeText(this, C3132a.f13129n, 0).show();
                    return;
                } else {
                    C3132a.f13130o = !C3132a.f13130o;
                    m8062X0();
                }
            } else if (C3108f.f12935o0 == id) {
                PreviewActivity.m8027U0(this, -1, 0);
                return;
            } else if (C3108f.f12914e == id) {
                m8069Q0(11);
                return;
            } else if (C3108f.f12885F != id) {
                if (C3108f.f12937p0 != id) {
                    return;
                }
                m8061Y0();
                PuzzleSelectorActivity.m7972H0(this);
                return;
            }
            m8061Y0();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C3110h.f12956a);
        m8073M0();
        m8082D0();
        if (!C3132a.f13134s && C3132a.f13115A == null) {
            finish();
            return;
        }
        m8071O0();
        if (C3146a.m14981a(this, m8076J0())) {
            m8074L0();
        } else {
            this.f20039Q.setVisibility(0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C3119a c3119a = this.f20044u;
        if (c3119a != null) {
            c3119a.m15033h();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.C0433a.AbstractC0436c
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        C3146a.m14980b(this, strArr, iArr, new C5156b());
    }
}
