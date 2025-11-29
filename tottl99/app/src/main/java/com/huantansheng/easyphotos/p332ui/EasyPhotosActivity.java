package com.huantansheng.easyphotos.p332ui;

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
import androidx.appcompat.app.AbstractC0051a;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.C0453b;
import androidx.recyclerview.widget.AbstractC0755s;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p332ui.p333a.C5154a;
import com.huantansheng.easyphotos.p332ui.p333a.C5158b;
import com.huantansheng.easyphotos.p332ui.widget.PressedTextView;
import com.just.agentweb.AgentWebPermissions;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import p063c.p219j.p220a.C3086b;
import p063c.p219j.p220a.C3087c;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3091g;
import p063c.p219j.p220a.C3092h;
import p063c.p219j.p220a.C3094j;
import p063c.p219j.p220a.p224n.p225a.AbstractC3099a;
import p063c.p219j.p220a.p224n.p226b.C3101a;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;
import p063c.p219j.p220a.p231o.C3113a;
import p063c.p219j.p220a.p232p.C3114a;
import p063c.p219j.p220a.p233q.p234a.C3115a;
import p063c.p219j.p220a.p233q.p235b.C3116a;
import p063c.p219j.p220a.p233q.p236c.C3117a;
import p063c.p219j.p220a.p233q.p237d.C3126a;
import p063c.p219j.p220a.p233q.p237d.C3127b;
import p063c.p219j.p220a.p233q.p238e.C3128a;
import p063c.p219j.p220a.p233q.p239f.C3130a;
import p063c.p219j.p220a.p233q.p240g.C3132b;
import p063c.p219j.p220a.p233q.p241h.C3133a;

/* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity */
/* loaded from: classes.dex */
public class EasyPhotosActivity extends AppCompatActivity implements C5154a.AbstractC5157c, C5158b.AbstractC5163e, AbstractC3099a, View.OnClickListener {

    /* renamed from: A */
    private GridLayoutManager f20012A;

    /* renamed from: B */
    private RecyclerView f20013B;

    /* renamed from: C */
    private C5154a f20014C;

    /* renamed from: D */
    private RelativeLayout f20015D;

    /* renamed from: G */
    private PressedTextView f20016G;

    /* renamed from: H */
    private PressedTextView f20017H;

    /* renamed from: I */
    private PressedTextView f20018I;

    /* renamed from: J */
    private TextView f20019J;

    /* renamed from: K */
    private AnimatorSet f20020K;

    /* renamed from: L */
    private AnimatorSet f20021L;

    /* renamed from: N */
    private ImageView f20023N;

    /* renamed from: O */
    private TextView f20024O;

    /* renamed from: P */
    private LinearLayout f20025P;

    /* renamed from: Q */
    private RelativeLayout f20026Q;

    /* renamed from: R */
    private TextView f20027R;

    /* renamed from: S */
    private View f20028S;

    /* renamed from: t */
    private File f20030t;

    /* renamed from: u */
    private C3101a f20031u;

    /* renamed from: y */
    private RecyclerView f20035y;

    /* renamed from: z */
    private C5158b f20036z;

    /* renamed from: v */
    private ArrayList<Object> f20032v = new ArrayList<>();

    /* renamed from: w */
    private ArrayList<Object> f20033w = new ArrayList<>();

    /* renamed from: x */
    private ArrayList<C3106c> f20034x = new ArrayList<>();

    /* renamed from: M */
    private int f20022M = 0;

    /* renamed from: T */
    private Uri f20029T = null;

    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$a */
    /* loaded from: classes.dex */
    public class C5129a implements C3101a.AbstractC3103b {

        /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$a$a */
        /* loaded from: classes.dex */
        class RunnableC5130a implements Runnable {
            RunnableC5130a() {
                C5129a.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                EasyPhotosActivity.this.m23149U0();
            }
        }

        C5129a() {
            EasyPhotosActivity.this = r1;
        }

        @Override // p063c.p219j.p220a.p224n.p226b.C3101a.AbstractC3103b
        /* renamed from: a */
        public void mo10524a() {
            EasyPhotosActivity.this.runOnUiThread(new RunnableC5130a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$b */
    /* loaded from: classes.dex */
    public class C5131b implements C3128a.AbstractC3129a {

        /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$b$a */
        /* loaded from: classes.dex */
        class View$OnClickListenerC5132a implements View.OnClickListener {
            View$OnClickListenerC5132a() {
                C5131b.this = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EasyPhotosActivity easyPhotosActivity = EasyPhotosActivity.this;
                if (C3128a.m14786a(easyPhotosActivity, easyPhotosActivity.mo18686J0())) {
                    EasyPhotosActivity.this.m23140L0();
                }
            }
        }

        /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$b$b */
        /* loaded from: classes.dex */
        class View$OnClickListenerC5133b implements View.OnClickListener {
            View$OnClickListenerC5133b() {
                C5131b.this = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EasyPhotosActivity easyPhotosActivity = EasyPhotosActivity.this;
                C3130a.m14793a(easyPhotosActivity, easyPhotosActivity.getPackageName());
            }
        }

        C5131b() {
            EasyPhotosActivity.this = r1;
        }

        @Override // p063c.p219j.p220a.p233q.p238e.C3128a.AbstractC3129a
        /* renamed from: a */
        public void mo10562a() {
            EasyPhotosActivity.this.m23140L0();
        }

        @Override // p063c.p219j.p220a.p233q.p238e.C3128a.AbstractC3129a
        /* renamed from: b */
        public void mo10563b() {
            EasyPhotosActivity.this.f20027R.setText(C3094j.f12974g);
            EasyPhotosActivity.this.f20026Q.setOnClickListener(new View$OnClickListenerC5133b());
        }

        @Override // p063c.p219j.p220a.p233q.p238e.C3128a.AbstractC3129a
        /* renamed from: c */
        public void mo10564c() {
            EasyPhotosActivity.this.f20027R.setText(C3094j.f12973f);
            EasyPhotosActivity.this.f20026Q.setOnClickListener(new View$OnClickListenerC5132a());
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$c */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5134c implements View.OnClickListener {
        View$OnClickListenerC5134c() {
            EasyPhotosActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EasyPhotosActivity easyPhotosActivity = EasyPhotosActivity.this;
            C3130a.m14793a(easyPhotosActivity, easyPhotosActivity.getPackageName());
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$d */
    /* loaded from: classes.dex */
    public class C5135d extends GridLayoutManager.AbstractC0642c {
        C5135d() {
            EasyPhotosActivity.this = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0642c
        public int getSpanSize(int i) {
            if (i == 0) {
                return EasyPhotosActivity.this.f20012A.mo3668h3();
            }
            return 1;
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$e */
    /* loaded from: classes.dex */
    public class C5136e extends AnimatorListenerAdapter {
        C5136e() {
            EasyPhotosActivity.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            EasyPhotosActivity.this.f20015D.setVisibility(8);
        }
    }

    /* renamed from: D0 */
    private void m23134D0() {
        if (Build.VERSION.SDK_INT >= 23) {
            int statusBarColor = getWindow().getStatusBarColor();
            if (statusBarColor == 0) {
                statusBarColor = C0453b.m2466b(this, C3087c.f12851a);
            }
            if (!C3115a.m14769a(statusBarColor)) {
                return;
            }
            C3132b.m14800a().mo10567h(this, true);
        }
    }

    /* renamed from: E0 */
    private void m23135E0(C3106c c3106c) {
        Integer num;
        C3127b.m14785b(this, c3106c.f13089c);
        c3106c.f13097k = C3114a.f13124o;
        this.f20031u.f13075b.mo10528e(this.f20031u.mo10519c(this)).mo10530a(0, c3106c);
        String absolutePath = new File(c3106c.f13089c).getParentFile().getAbsolutePath();
        String m14771a = C3116a.m14771a(absolutePath);
        this.f20031u.f13075b.mo10525b(m14771a, absolutePath, c3106c.f13089c, c3106c.f13087a);
        this.f20031u.f13075b.mo10528e(m14771a).mo10530a(0, c3106c);
        this.f20033w.clear();
        this.f20033w.addAll(this.f20031u.mo10518b());
        if (C3114a.m14764b()) {
            int i = 2;
            if (this.f20033w.size() < 3) {
                i = this.f20033w.size() - 1;
            }
            this.f20033w.add(i, C3114a.f13117h);
        }
        this.f20014C.notifyDataSetChanged();
        if (C3114a.f13113d == 1) {
            C3113a.m14750b();
        } else if (C3113a.m14751c() >= C3114a.f13113d) {
            num = null;
            mo18691m(num);
            this.f20013B.mo3848l1(0);
            this.f20014C.mo18726f(0);
            m23155b1();
        }
        num = Integer.valueOf(C3113a.m14749a(c3106c));
        mo18691m(num);
        this.f20013B.mo3848l1(0);
        this.f20014C.mo18726f(0);
        m23155b1();
    }

    /* renamed from: G0 */
    private void m23136G0() {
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
            this.f20030t = File.createTempFile("IMG", ".jpg", externalStoragePublicDirectory);
        } catch (IOException e) {
            e.printStackTrace();
            this.f20030t = null;
        }
    }

    /* renamed from: H0 */
    private Uri m23137H0() {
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
    private void m23138I0() {
        Iterator<C3106c> it = C3113a.f13108a.iterator();
        while (it.hasNext()) {
            C3106c next = it.next();
            try {
                if (next.f13091e == 0 || next.f13092f == 0) {
                    C3117a.m14773b(this, next);
                }
                if (C3117a.m14775d(this, next).booleanValue()) {
                    int i = next.f13091e;
                    next.f13091e = next.f13092f;
                    next.f13092f = i;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        Intent intent = new Intent();
        C3113a.m14759k();
        this.f20034x.addAll(C3113a.f13108a);
        intent.putParcelableArrayListExtra("keyOfEasyPhotosResult", this.f20034x);
        intent.putExtra("keyOfEasyPhotosResultSelectedOriginal", C3114a.f13124o);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: K0 */
    private C3106c m23139K0(Uri uri) {
        Cursor query = getContentResolver().query(uri, null, null, null, null);
        C3106c c3106c = null;
        if (query == null) {
            return null;
        }
        if (query.moveToFirst()) {
            String string = query.getString(query.getColumnIndex("_data"));
            String string2 = query.getString(query.getColumnIndex("_display_name"));
            long j = query.getLong(query.getColumnIndex("date_modified"));
            String string3 = query.getString(query.getColumnIndex("mime_type"));
            c3106c = new C3106c(string2, uri, string, j, query.getInt(query.getColumnIndex("width")), query.getInt(query.getColumnIndex("height")), query.getLong(query.getColumnIndex("_size")), 0L, string3);
        }
        query.close();
        return c3106c;
    }

    /* renamed from: L0 */
    public void m23140L0() {
        this.f20026Q.setVisibility(8);
        if (C3114a.f13128s) {
            m23145Q0(11);
            return;
        }
        C5129a c5129a = new C5129a();
        C3101a m14721e = C3101a.m14721e();
        this.f20031u = m14721e;
        m14721e.mo10521g(this, c5129a);
    }

    /* renamed from: M0 */
    private void m23141M0() {
        AbstractC0051a mo195n0 = mo195n0();
        if (mo195n0 != null) {
            mo195n0.mo230l();
        }
    }

    /* renamed from: N0 */
    private void m23142N0() {
        this.f20013B = (RecyclerView) findViewById(C3090f.f12901a0);
        this.f20033w.clear();
        this.f20033w.addAll(this.f20031u.mo10518b());
        if (C3114a.m14764b()) {
            int i = 2;
            if (this.f20033w.size() < 3) {
                i = this.f20033w.size() - 1;
            }
            this.f20033w.add(i, C3114a.f13117h);
        }
        this.f20014C = new C5154a(this, this.f20033w, 0, this);
        this.f20013B.setLayoutManager(new LinearLayoutManager(this));
        this.f20013B.setAdapter(this.f20014C);
    }

    /* renamed from: O0 */
    private void m23143O0() {
        this.f20028S = findViewById(C3090f.f12885L);
        this.f20026Q = (RelativeLayout) findViewById(C3090f.f12898Y);
        this.f20027R = (TextView) findViewById(C3090f.f12927n0);
        this.f20015D = (RelativeLayout) findViewById(C3090f.f12899Z);
        this.f20024O = (TextView) findViewById(C3090f.f12941u0);
        if (C3114a.m14768f()) {
            this.f20024O.setText(C3094j.f12986s);
        }
        findViewById(C3090f.f12879F).setVisibility((C3114a.f13129t || C3114a.f13133x || C3114a.f13121l) ? 0 : 8);
        m23153Z0(C3090f.f12920k);
    }

    /* renamed from: P0 */
    private void m23144P0() {
        if (this.f20031u.mo10518b().isEmpty()) {
            Toast.makeText(this, C3094j.f12972e, 1).show();
            if (C3114a.f13126q) {
                m23145Q0(11);
                return;
            } else {
                finish();
                return;
            }
        }
        C3086b.m14714g(this);
        if (C3114a.m14765c()) {
            findViewById(C3090f.f12892S).setVisibility(8);
        }
        this.f20023N = (ImageView) findViewById(C3090f.f12908e);
        if (C3114a.f13126q && C3114a.m14766d()) {
            this.f20023N.setVisibility(0);
        }
        if (!C3114a.f13129t) {
            findViewById(C3090f.f12931p0).setVisibility(8);
        }
        this.f20025P = (LinearLayout) findViewById(C3090f.f12888O);
        int integer = getResources().getInteger(C3091g.f12949a);
        PressedTextView pressedTextView = (PressedTextView) findViewById(C3090f.f12909e0);
        this.f20016G = pressedTextView;
        pressedTextView.setText(this.f20031u.mo10518b().get(0).f13082a);
        this.f20017H = (PressedTextView) findViewById(C3090f.f12919j0);
        RecyclerView recyclerView = (RecyclerView) findViewById(C3090f.f12903b0);
        this.f20035y = recyclerView;
        ((AbstractC0755s) recyclerView.getItemAnimator()).mo4576Q(false);
        this.f20032v.clear();
        this.f20032v.addAll(this.f20031u.mo10520d(0));
        if (C3114a.m14765c()) {
            this.f20032v.add(0, C3114a.f13116g);
        }
        if (C3114a.f13126q && !C3114a.m14766d()) {
            this.f20032v.add(C3114a.m14765c() ? 1 : 0, null);
        }
        this.f20036z = new C5158b(this, this.f20032v, this);
        this.f20012A = new GridLayoutManager(this, integer);
        if (C3114a.m14765c()) {
            this.f20012A.mo3671q3(new C5135d());
        }
        this.f20035y.setLayoutManager(this.f20012A);
        this.f20035y.setAdapter(this.f20036z);
        TextView textView = (TextView) findViewById(C3090f.f12925m0);
        this.f20019J = textView;
        if (C3114a.f13121l) {
            m23152X0();
        } else {
            textView.setVisibility(8);
        }
        this.f20018I = (PressedTextView) findViewById(C3090f.f12929o0);
        m23142N0();
        m23155b1();
        m23153Z0(C3090f.f12918j, C3090f.f12917i0, C3090f.f12879F, C3090f.f12931p0);
        m23154a1(this.f20016G, this.f20015D, this.f20017H, this.f20019J, this.f20018I, this.f20023N);
    }

    /* renamed from: Q0 */
    private void m23145Q0(int i) {
        if (!TextUtils.isEmpty(C3114a.f13125p)) {
            if (mo18684F0()) {
                m23160g1(i);
                return;
            }
            this.f20026Q.setVisibility(0);
            this.f20027R.setText(C3094j.f12974g);
            this.f20026Q.setOnClickListener(new View$OnClickListenerC5134c());
            return;
        }
        throw new RuntimeException("AlbumBuilder : 请执行 setFileProviderAuthority()方法");
    }

    /* renamed from: R0 */
    private void m23146R0() {
        m23147S0();
        m23148T0();
    }

    /* renamed from: S0 */
    private void m23147S0() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20013B, "translationY", 0.0f, this.f20028S.getTop());
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20015D, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20020K = animatorSet;
        animatorSet.addListener(new C5136e());
        this.f20020K.setInterpolator(new AccelerateInterpolator());
        this.f20020K.play(ofFloat).with(ofFloat2);
    }

    /* renamed from: T0 */
    private void m23148T0() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20013B, "translationY", this.f20028S.getTop(), 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20015D, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20021L = animatorSet;
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f20021L.play(ofFloat).with(ofFloat2);
    }

    /* renamed from: U0 */
    public void m23149U0() {
        m23144P0();
    }

    /* renamed from: V0 */
    private void m23150V0() {
        File file = new File(this.f20030t.getParentFile(), String.format("IMG_%s.jpg", new SimpleDateFormat("yyyyMMdd_HH_mm_ss", Locale.getDefault()).format(new Date())));
        if (!file.exists() && this.f20030t.renameTo(file)) {
            this.f20030t = file;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.f20030t.getAbsolutePath(), options);
        C3127b.m14784a(this, this.f20030t);
        if (!C3114a.f13128s && !this.f20031u.mo10518b().isEmpty()) {
            m23135E0(new C3106c(this.f20030t.getName(), C3133a.m14816c(this, this.f20030t), this.f20030t.getAbsolutePath(), this.f20030t.lastModified() / 1000, options.outWidth, options.outHeight, this.f20030t.length(), C3126a.m14783b(this.f20030t.getAbsolutePath()), options.outMimeType));
            return;
        }
        Intent intent = new Intent();
        C3106c c3106c = new C3106c(this.f20030t.getName(), C3133a.m14816c(this, this.f20030t), this.f20030t.getAbsolutePath(), this.f20030t.lastModified() / 1000, options.outWidth, options.outHeight, this.f20030t.length(), C3126a.m14783b(this.f20030t.getAbsolutePath()), options.outMimeType);
        c3106c.f13097k = C3114a.f13124o;
        this.f20034x.add(c3106c);
        intent.putParcelableArrayListExtra("keyOfEasyPhotosResult", this.f20034x);
        intent.putExtra("keyOfEasyPhotosResultSelectedOriginal", C3114a.f13124o);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: W0 */
    private void m23151W0() {
        C3106c m23139K0 = m23139K0(this.f20029T);
        if (m23139K0 == null) {
            Log.e("easyPhotos", "onCameraResultForQ() -》photo = null");
            return;
        }
        C3127b.m14784a(this, new File(m23139K0.f13089c));
        if (!C3114a.f13128s && !this.f20031u.mo10518b().isEmpty()) {
            m23135E0(m23139K0);
            return;
        }
        Intent intent = new Intent();
        m23139K0.f13097k = C3114a.f13124o;
        this.f20034x.add(m23139K0);
        intent.putParcelableArrayListExtra("keyOfEasyPhotosResult", this.f20034x);
        intent.putExtra("keyOfEasyPhotosResultSelectedOriginal", C3114a.f13124o);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: X0 */
    private void m23152X0() {
        TextView textView;
        int i;
        if (!C3114a.f13121l) {
            return;
        }
        if (C3114a.f13124o) {
            textView = this.f20019J;
            i = C3087c.f12852b;
        } else if (C3114a.f13122m) {
            textView = this.f20019J;
            i = C3087c.f12853c;
        } else {
            textView = this.f20019J;
            i = C3087c.f12854d;
        }
        textView.setTextColor(C0453b.m2466b(this, i));
    }

    /* renamed from: Z0 */
    private void m23153Z0(int... iArr) {
        for (int i : iArr) {
            findViewById(i).setOnClickListener(this);
        }
    }

    /* renamed from: a1 */
    private void m23154a1(View... viewArr) {
        for (View view : viewArr) {
            view.setOnClickListener(this);
        }
    }

    /* renamed from: b1 */
    private void m23155b1() {
        if (C3113a.m14758j()) {
            if (this.f20017H.getVisibility() == 0) {
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f);
                scaleAnimation.setDuration(200L);
                this.f20017H.startAnimation(scaleAnimation);
            }
            this.f20017H.setVisibility(4);
            this.f20018I.setVisibility(4);
        } else {
            if (4 == this.f20017H.getVisibility()) {
                ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f);
                scaleAnimation2.setDuration(200L);
                this.f20017H.startAnimation(scaleAnimation2);
            }
            this.f20017H.setVisibility(0);
            this.f20018I.setVisibility(0);
        }
        this.f20017H.setText(getString(C3094j.f12976i, new Object[]{Integer.valueOf(C3113a.m14751c()), Integer.valueOf(C3114a.f13113d)}));
    }

    /* renamed from: c1 */
    private void m23156c1(boolean z) {
        AnimatorSet animatorSet;
        if (this.f20021L == null) {
            m23146R0();
        }
        if (z) {
            this.f20015D.setVisibility(0);
            animatorSet = this.f20021L;
        } else {
            animatorSet = this.f20020K;
        }
        animatorSet.start();
    }

    /* renamed from: d1 */
    public static void m23157d1(Activity activity, int i) {
        activity.startActivityForResult(new Intent(activity, EasyPhotosActivity.class), i);
    }

    /* renamed from: e1 */
    public static void m23158e1(Fragment fragment, int i) {
        fragment.startActivityForResult(new Intent(fragment.getActivity(), EasyPhotosActivity.class), i);
    }

    /* renamed from: f1 */
    public static void m23159f1(androidx.fragment.app.Fragment fragment, int i) {
        fragment.startActivityForResult(new Intent(fragment.getContext(), EasyPhotosActivity.class), i);
    }

    /* renamed from: g1 */
    private void m23160g1(int i) {
        int i2;
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) == null) {
            i2 = C3094j.f12971d;
        } else if (Build.VERSION.SDK_INT > 28) {
            Uri m23137H0 = m23137H0();
            this.f20029T = m23137H0;
            intent.putExtra("output", m23137H0);
            intent.addFlags(2);
            startActivityForResult(intent, i);
            return;
        } else {
            m23136G0();
            File file = this.f20030t;
            if (file != null && file.exists()) {
                Parcelable m14816c = C3133a.m14816c(this, this.f20030t);
                intent.addFlags(1);
                intent.putExtra("output", m14816c);
                startActivityForResult(intent, i);
                return;
            }
            i2 = C3094j.f12969b;
        }
        Toast.makeText(this, i2, 0).show();
    }

    /* renamed from: h1 */
    private void m23161h1(int i) {
        this.f20022M = i;
        this.f20032v.clear();
        this.f20032v.addAll(this.f20031u.mo10520d(i));
        if (C3114a.m14765c()) {
            this.f20032v.add(0, C3114a.f13116g);
        }
        if (C3114a.f13126q && !C3114a.m14766d()) {
            this.f20032v.add(C3114a.m14765c() ? 1 : 0, null);
        }
        this.f20036z.mo18728f();
        this.f20035y.mo3848l1(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: F0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo18684F0() {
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

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5158b.AbstractC5163e
    /* renamed from: I */
    public void mo18685I() {
        m23155b1();
    }

    /* renamed from: J0 */
    protected String[] mo18686J0() {
        return C3114a.f13126q ? Build.VERSION.SDK_INT >= 16 ? new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"} : Build.VERSION.SDK_INT >= 16 ? new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5158b.AbstractC5163e
    /* renamed from: N */
    public void mo18687N() {
        m23145Q0(11);
    }

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5154a.AbstractC5157c
    /* renamed from: Q */
    public void mo18688Q(int i, int i2) {
        m23161h1(i2);
        m23156c1(false);
        this.f20016G.setText(this.f20031u.mo10518b().get(i2).f13082a);
    }

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5158b.AbstractC5163e
    /* renamed from: R */
    public void mo18689R(int i, int i2) {
        PreviewActivity.m23197U0(this, this.f20022M, i2);
    }

    /* renamed from: Y0 */
    public void mo18690Y0() {
        LinearLayout linearLayout = this.f20025P;
        if (linearLayout == null) {
            return;
        }
        if (linearLayout.getVisibility() == 0) {
            this.f20025P.setVisibility(4);
            if (!C3114a.f13126q || !C3114a.m14766d()) {
                return;
            }
            this.f20023N.setVisibility(0);
            return;
        }
        this.f20025P.setVisibility(0);
        if (!C3114a.f13126q || !C3114a.m14766d()) {
            return;
        }
        this.f20023N.setVisibility(4);
    }

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5158b.AbstractC5163e
    /* renamed from: m */
    public void mo18691m(Integer num) {
        String string;
        if (num == null) {
            Toast.makeText(this, C3114a.m14768f() ? getString(C3094j.f12982o, new Object[]{Integer.valueOf(C3114a.f13113d)}) : C3114a.f13132w ? getString(C3094j.f12980m, new Object[]{Integer.valueOf(C3114a.f13113d)}) : getString(C3094j.f12981n, new Object[]{Integer.valueOf(C3114a.f13113d)}), 0).show();
            return;
        }
        int intValue = num.intValue();
        if (intValue == -2) {
            string = getString(C3094j.f12982o, new Object[]{Integer.valueOf(C3114a.f13115f)});
        } else if (intValue != -1) {
            return;
        } else {
            string = getString(C3094j.f12981n, new Object[]{Integer.valueOf(C3114a.f13114e)});
        }
        Toast.makeText(this, string, 0).show();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 14) {
            if (C3128a.m14786a(this, mo18686J0())) {
                m23140L0();
            } else {
                this.f20026Q.setVisibility(0);
            }
        } else if (i2 != -1) {
            if (i2 != 0) {
                return;
            }
            if (11 != i) {
                if (13 != i) {
                    return;
                }
                m23152X0();
                return;
            }
            File file = this.f20030t;
            if (file != null && file.exists()) {
                this.f20030t.delete();
                this.f20030t = null;
            }
            if (!C3114a.f13128s) {
                return;
            }
            finish();
        } else if (11 == i) {
            if (Build.VERSION.SDK_INT > 28) {
                m23151W0();
                return;
            }
            File file2 = this.f20030t;
            if (file2 == null || !file2.exists()) {
                throw new RuntimeException("EasyPhotos拍照保存的图片不存在");
            }
            m23150V0();
        } else if (13 != i) {
            if (16 != i) {
                return;
            }
            m23135E0((C3106c) intent.getParcelableExtra("keyOfEasyPhotosResult"));
        } else if (intent.getBooleanExtra("keyOfPreviewClickDone", false)) {
            m23138I0();
        } else {
            this.f20036z.mo18728f();
            m23152X0();
            m23155b1();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        RelativeLayout relativeLayout = this.f20015D;
        if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
            m23156c1(false);
            return;
        }
        LinearLayout linearLayout = this.f20025P;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            mo18690Y0();
            return;
        }
        C3101a c3101a = this.f20031u;
        if (c3101a != null) {
            c3101a.mo10522h();
        }
        if (C3114a.m14765c()) {
            this.f20036z.mo18729g();
        }
        if (C3114a.m14764b()) {
            this.f20014C.mo18725e();
        }
        setResult(0);
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        boolean z = true;
        if (C3090f.f12909e0 == id || C3090f.f12918j == id) {
            if (8 != this.f20015D.getVisibility()) {
                z = false;
            }
            m23156c1(z);
        } else if (C3090f.f12899Z == id) {
            m23156c1(false);
        } else if (C3090f.f12920k == id) {
            onBackPressed();
        } else if (C3090f.f12919j0 == id) {
            m23138I0();
        } else {
            if (C3090f.f12917i0 == id) {
                if (C3113a.m14758j()) {
                    mo18690Y0();
                    return;
                }
                C3113a.m14760l();
                this.f20036z.mo18728f();
                m23155b1();
            } else if (C3090f.f12925m0 == id) {
                if (!C3114a.f13122m) {
                    Toast.makeText(this, C3114a.f13123n, 0).show();
                    return;
                } else {
                    C3114a.f13124o = !C3114a.f13124o;
                    m23152X0();
                }
            } else if (C3090f.f12929o0 == id) {
                PreviewActivity.m23197U0(this, -1, 0);
                return;
            } else if (C3090f.f12908e == id) {
                m23145Q0(11);
                return;
            } else if (C3090f.f12879F != id) {
                if (C3090f.f12931p0 != id) {
                    return;
                }
                mo18690Y0();
                PuzzleSelectorActivity.m23261H0(this);
                return;
            }
            mo18690Y0();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C3092h.f12950a);
        m23141M0();
        m23134D0();
        if (!C3114a.f13128s && C3114a.f13109A == null) {
            finish();
            return;
        }
        m23143O0();
        if (C3128a.m14786a(this, mo18686J0())) {
            m23140L0();
        } else {
            this.f20026Q.setVisibility(0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C3101a c3101a = this.f20031u;
        if (c3101a != null) {
            c3101a.mo10522h();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.C0422a.AbstractC0425c
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        C3128a.m14787b(this, strArr, iArr, new C5131b());
    }
}
