package com.huantansheng.easyphotos.p336ui;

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
import androidx.recyclerview.widget.AbstractC0779s;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p336ui.p337a.C5252a;
import com.huantansheng.easyphotos.p336ui.p337a.C5256b;
import com.huantansheng.easyphotos.p336ui.widget.PressedTextView;
import com.just.agentweb.AgentWebPermissions;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import p063c.p221k.p222a.C3128b;
import p063c.p221k.p222a.C3129c;
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3133g;
import p063c.p221k.p222a.C3134h;
import p063c.p221k.p222a.C3136j;
import p063c.p221k.p222a.p226n.p227a.AbstractC3141a;
import p063c.p221k.p222a.p226n.p228b.C3143a;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p063c.p221k.p222a.p233o.C3155a;
import p063c.p221k.p222a.p234p.C3156a;
import p063c.p221k.p222a.p235q.p236a.C3157a;
import p063c.p221k.p222a.p235q.p237b.C3158a;
import p063c.p221k.p222a.p235q.p238c.C3159a;
import p063c.p221k.p222a.p235q.p239d.C3168a;
import p063c.p221k.p222a.p235q.p239d.C3169b;
import p063c.p221k.p222a.p235q.p240e.C3170a;
import p063c.p221k.p222a.p235q.p241f.C3172a;
import p063c.p221k.p222a.p235q.p242g.C3174b;
import p063c.p221k.p222a.p235q.p243h.C3175a;

/* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity */
/* loaded from: classes.dex */
public class EasyPhotosActivity extends AppCompatActivity implements C5252a.AbstractC5255c, C5256b.AbstractC5261e, AbstractC3141a, View.OnClickListener {

    /* renamed from: A */
    private GridLayoutManager f20198A;

    /* renamed from: B */
    private RecyclerView f20199B;

    /* renamed from: C */
    private C5252a f20200C;

    /* renamed from: D */
    private RelativeLayout f20201D;

    /* renamed from: G */
    private PressedTextView f20202G;

    /* renamed from: H */
    private PressedTextView f20203H;

    /* renamed from: I */
    private PressedTextView f20204I;

    /* renamed from: J */
    private TextView f20205J;

    /* renamed from: K */
    private AnimatorSet f20206K;

    /* renamed from: L */
    private AnimatorSet f20207L;

    /* renamed from: N */
    private ImageView f20209N;

    /* renamed from: O */
    private TextView f20210O;

    /* renamed from: P */
    private LinearLayout f20211P;

    /* renamed from: Q */
    private RelativeLayout f20212Q;

    /* renamed from: R */
    private TextView f20213R;

    /* renamed from: S */
    private View f20214S;

    /* renamed from: t */
    private File f20216t;

    /* renamed from: u */
    private C3143a f20217u;

    /* renamed from: y */
    private RecyclerView f20221y;

    /* renamed from: z */
    private C5256b f20222z;

    /* renamed from: v */
    private ArrayList<Object> f20218v = new ArrayList<>();

    /* renamed from: w */
    private ArrayList<Object> f20219w = new ArrayList<>();

    /* renamed from: x */
    private ArrayList<C3148c> f20220x = new ArrayList<>();

    /* renamed from: M */
    private int f20208M = 0;

    /* renamed from: T */
    private Uri f20215T = null;

    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$a */
    /* loaded from: classes.dex */
    public class C5227a implements C3143a.AbstractC3145b {

        /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$a$a */
        /* loaded from: classes.dex */
        class RunnableC5228a implements Runnable {
            RunnableC5228a() {
                C5227a.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                EasyPhotosActivity.this.m8972e1();
            }
        }

        C5227a() {
            EasyPhotosActivity.this = r1;
        }

        @Override // p063c.p221k.p222a.p226n.p228b.C3143a.AbstractC3145b
        /* renamed from: a */
        public void mo8958a() {
            EasyPhotosActivity.this.runOnUiThread(new RunnableC5228a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$b */
    /* loaded from: classes.dex */
    public class C5229b implements C3170a.AbstractC3171a {

        /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$b$a */
        /* loaded from: classes.dex */
        class View$OnClickListenerC5230a implements View.OnClickListener {
            View$OnClickListenerC5230a() {
                C5229b.this = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EasyPhotosActivity easyPhotosActivity = EasyPhotosActivity.this;
                if (C3170a.m15982a(easyPhotosActivity, easyPhotosActivity.m8983T0())) {
                    EasyPhotosActivity.this.m8981V0();
                }
            }
        }

        /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$b$b */
        /* loaded from: classes.dex */
        class View$OnClickListenerC5231b implements View.OnClickListener {
            View$OnClickListenerC5231b() {
                C5229b.this = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EasyPhotosActivity easyPhotosActivity = EasyPhotosActivity.this;
                C3172a.m15978a(easyPhotosActivity, easyPhotosActivity.getPackageName());
            }
        }

        C5229b() {
            EasyPhotosActivity.this = r1;
        }

        @Override // p063c.p221k.p222a.p235q.p240e.C3170a.AbstractC3171a
        /* renamed from: a */
        public void mo8892a() {
            EasyPhotosActivity.this.m8981V0();
        }

        @Override // p063c.p221k.p222a.p235q.p240e.C3170a.AbstractC3171a
        /* renamed from: b */
        public void mo8891b() {
            EasyPhotosActivity.this.f20213R.setText(C3136j.f13008g);
            EasyPhotosActivity.this.f20212Q.setOnClickListener(new View$OnClickListenerC5231b());
        }

        @Override // p063c.p221k.p222a.p235q.p240e.C3170a.AbstractC3171a
        /* renamed from: c */
        public void mo8890c() {
            EasyPhotosActivity.this.f20213R.setText(C3136j.f13007f);
            EasyPhotosActivity.this.f20212Q.setOnClickListener(new View$OnClickListenerC5230a());
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$c */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5232c implements View.OnClickListener {
        View$OnClickListenerC5232c() {
            EasyPhotosActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EasyPhotosActivity easyPhotosActivity = EasyPhotosActivity.this;
            C3172a.m15978a(easyPhotosActivity, easyPhotosActivity.getPackageName());
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$d */
    /* loaded from: classes.dex */
    public class C5233d extends GridLayoutManager.AbstractC0659c {
        C5233d() {
            EasyPhotosActivity.this = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0659c
        public int getSpanSize(int i) {
            if (i == 0) {
                return EasyPhotosActivity.this.f20198A.m24920h3();
            }
            return 1;
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.EasyPhotosActivity$e */
    /* loaded from: classes.dex */
    public class C5234e extends AnimatorListenerAdapter {
        C5234e() {
            EasyPhotosActivity.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            EasyPhotosActivity.this.f20201D.setVisibility(8);
        }
    }

    /* renamed from: N0 */
    private void m8989N0() {
        if (Build.VERSION.SDK_INT >= 23) {
            int statusBarColor = getWindow().getStatusBarColor();
            if (statusBarColor == 0) {
                statusBarColor = C0464b.m25682b(this, C3129c.f12885a);
            }
            if (!C3157a.m15996a(statusBarColor)) {
                return;
            }
            C3174b.m15971a().m15964h(this, true);
        }
    }

    /* renamed from: O0 */
    private void m8988O0(C3148c c3148c) {
        Integer num;
        C3169b.m15983b(this, c3148c.f13123c);
        c3148c.f13131k = C3156a.f13158o;
        this.f20217u.f13109b.m16029e(this.f20217u.m16039c(this)).m16027a(0, c3148c);
        String absolutePath = new File(c3148c.f13123c).getParentFile().getAbsolutePath();
        String m15994a = C3158a.m15994a(absolutePath);
        this.f20217u.f13109b.m16032b(m15994a, absolutePath, c3148c.f13123c, c3148c.f13121a);
        this.f20217u.f13109b.m16029e(m15994a).m16027a(0, c3148c);
        this.f20219w.clear();
        this.f20219w.addAll(this.f20217u.m16040b());
        if (C3156a.m16001b()) {
            int i = 2;
            if (this.f20219w.size() < 3) {
                i = this.f20219w.size() - 1;
            }
            this.f20219w.add(i, C3156a.f13151h);
        }
        this.f20200C.notifyDataSetChanged();
        if (C3156a.f13147d == 1) {
            C3155a.m16015b();
        } else if (C3155a.m16014c() >= C3156a.f13147d) {
            num = null;
            mo8858o(num);
            this.f20199B.m24750m1(0);
            this.f20200C.m8872f(0);
            m8965l1();
        }
        num = Integer.valueOf(C3155a.m16016a(c3148c));
        mo8858o(num);
        this.f20199B.m24750m1(0);
        this.f20200C.m8872f(0);
        m8965l1();
    }

    /* renamed from: Q0 */
    private void m8986Q0() {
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
            this.f20216t = File.createTempFile("IMG", ".jpg", externalStoragePublicDirectory);
        } catch (IOException e) {
            e.printStackTrace();
            this.f20216t = null;
        }
    }

    /* renamed from: R0 */
    private Uri m8985R0() {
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

    /* renamed from: S0 */
    private void m8984S0() {
        Iterator<C3148c> it = C3155a.f13142a.iterator();
        while (it.hasNext()) {
            C3148c next = it.next();
            try {
                if (next.f13125e == 0 || next.f13126f == 0) {
                    C3159a.m15992b(this, next);
                }
                if (C3159a.m15990d(this, next).booleanValue()) {
                    int i = next.f13125e;
                    next.f13125e = next.f13126f;
                    next.f13126f = i;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        Intent intent = new Intent();
        C3155a.m16006k();
        this.f20220x.addAll(C3155a.f13142a);
        intent.putParcelableArrayListExtra("keyOfEasyPhotosResult", this.f20220x);
        intent.putExtra("keyOfEasyPhotosResultSelectedOriginal", C3156a.f13158o);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: U0 */
    private C3148c m8982U0(Uri uri) {
        Cursor query = getContentResolver().query(uri, null, null, null, null);
        C3148c c3148c = null;
        if (query == null) {
            return null;
        }
        if (query.moveToFirst()) {
            String string = query.getString(query.getColumnIndex("_data"));
            String string2 = query.getString(query.getColumnIndex("_display_name"));
            long j = query.getLong(query.getColumnIndex("date_modified"));
            String string3 = query.getString(query.getColumnIndex("mime_type"));
            c3148c = new C3148c(string2, uri, string, j, query.getInt(query.getColumnIndex("width")), query.getInt(query.getColumnIndex("height")), query.getLong(query.getColumnIndex("_size")), 0L, string3);
        }
        query.close();
        return c3148c;
    }

    /* renamed from: V0 */
    public void m8981V0() {
        this.f20212Q.setVisibility(8);
        if (C3156a.f13162s) {
            m8976a1(11);
            return;
        }
        C5227a c5227a = new C5227a();
        C3143a m16037e = C3143a.m16037e();
        this.f20217u = m16037e;
        m16037e.m16035g(this, c5227a);
    }

    /* renamed from: W0 */
    private void m8980W0() {
        AbstractC0061a m27476x0 = m27476x0();
        if (m27476x0 != null) {
            m27476x0.mo27280l();
        }
    }

    /* renamed from: X0 */
    private void m8979X0() {
        this.f20199B = (RecyclerView) findViewById(C3132f.f12935a0);
        this.f20219w.clear();
        this.f20219w.addAll(this.f20217u.m16040b());
        if (C3156a.m16001b()) {
            int i = 2;
            if (this.f20219w.size() < 3) {
                i = this.f20219w.size() - 1;
            }
            this.f20219w.add(i, C3156a.f13151h);
        }
        this.f20200C = new C5252a(this, this.f20219w, 0, this);
        this.f20199B.setLayoutManager(new LinearLayoutManager(this));
        this.f20199B.setAdapter(this.f20200C);
    }

    /* renamed from: Y0 */
    private void m8978Y0() {
        this.f20214S = findViewById(C3132f.f12919L);
        this.f20212Q = (RelativeLayout) findViewById(C3132f.f12932Y);
        this.f20213R = (TextView) findViewById(C3132f.f12961n0);
        this.f20201D = (RelativeLayout) findViewById(C3132f.f12933Z);
        this.f20210O = (TextView) findViewById(C3132f.f12975u0);
        if (C3156a.m15997f()) {
            this.f20210O.setText(C3136j.f13020s);
        }
        findViewById(C3132f.f12913F).setVisibility((C3156a.f13163t || C3156a.f13167x || C3156a.f13155l) ? 0 : 8);
        m8967j1(C3132f.f12954k);
    }

    /* renamed from: Z0 */
    private void m8977Z0() {
        if (this.f20217u.m16040b().isEmpty()) {
            Toast.makeText(this, C3136j.f13006e, 1).show();
            if (C3156a.f13160q) {
                m8976a1(11);
                return;
            } else {
                finish();
                return;
            }
        }
        C3128b.m16046h(this);
        if (C3156a.m16000c()) {
            findViewById(C3132f.f12926S).setVisibility(8);
        }
        this.f20209N = (ImageView) findViewById(C3132f.f12942e);
        if (C3156a.f13160q && C3156a.m15999d()) {
            this.f20209N.setVisibility(0);
        }
        if (!C3156a.f13163t) {
            findViewById(C3132f.f12965p0).setVisibility(8);
        }
        this.f20211P = (LinearLayout) findViewById(C3132f.f12922O);
        int integer = getResources().getInteger(C3133g.f12983a);
        PressedTextView pressedTextView = (PressedTextView) findViewById(C3132f.f12943e0);
        this.f20202G = pressedTextView;
        pressedTextView.setText(this.f20217u.m16040b().get(0).f13116a);
        this.f20203H = (PressedTextView) findViewById(C3132f.f12953j0);
        RecyclerView recyclerView = (RecyclerView) findViewById(C3132f.f12937b0);
        this.f20221y = recyclerView;
        ((AbstractC0779s) recyclerView.getItemAnimator()).m24103R(false);
        this.f20218v.clear();
        this.f20218v.addAll(this.f20217u.m16038d(0));
        if (C3156a.m16000c()) {
            this.f20218v.add(0, C3156a.f13150g);
        }
        if (C3156a.f13160q && !C3156a.m15999d()) {
            this.f20218v.add(C3156a.m16000c() ? 1 : 0, null);
        }
        this.f20222z = new C5256b(this, this.f20218v, this);
        this.f20198A = new GridLayoutManager(this, integer);
        if (C3156a.m16000c()) {
            this.f20198A.m24911q3(new C5233d());
        }
        this.f20221y.setLayoutManager(this.f20198A);
        this.f20221y.setAdapter(this.f20222z);
        TextView textView = (TextView) findViewById(C3132f.f12959m0);
        this.f20205J = textView;
        if (C3156a.f13155l) {
            m8969h1();
        } else {
            textView.setVisibility(8);
        }
        this.f20204I = (PressedTextView) findViewById(C3132f.f12963o0);
        m8979X0();
        m8965l1();
        m8967j1(C3132f.f12952j, C3132f.f12951i0, C3132f.f12913F, C3132f.f12965p0);
        m8966k1(this.f20202G, this.f20201D, this.f20203H, this.f20205J, this.f20204I, this.f20209N);
    }

    /* renamed from: a1 */
    private void m8976a1(int i) {
        if (!TextUtils.isEmpty(C3156a.f13159p)) {
            if (m8987P0()) {
                m8960q1(i);
                return;
            }
            this.f20212Q.setVisibility(0);
            this.f20213R.setText(C3136j.f13008g);
            this.f20212Q.setOnClickListener(new View$OnClickListenerC5232c());
            return;
        }
        throw new RuntimeException("AlbumBuilder : 请执行 setFileProviderAuthority()方法");
    }

    /* renamed from: b1 */
    private void m8975b1() {
        m8974c1();
        m8973d1();
    }

    /* renamed from: c1 */
    private void m8974c1() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20199B, "translationY", 0.0f, this.f20214S.getTop());
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20201D, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20206K = animatorSet;
        animatorSet.addListener(new C5234e());
        this.f20206K.setInterpolator(new AccelerateInterpolator());
        this.f20206K.play(ofFloat).with(ofFloat2);
    }

    /* renamed from: d1 */
    private void m8973d1() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20199B, "translationY", this.f20214S.getTop(), 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20201D, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20207L = animatorSet;
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f20207L.play(ofFloat).with(ofFloat2);
    }

    /* renamed from: e1 */
    public void m8972e1() {
        m8977Z0();
    }

    /* renamed from: f1 */
    private void m8971f1() {
        File file = new File(this.f20216t.getParentFile(), String.format("IMG_%s.jpg", new SimpleDateFormat("yyyyMMdd_HH_mm_ss", Locale.getDefault()).format(new Date())));
        if (!file.exists() && this.f20216t.renameTo(file)) {
            this.f20216t = file;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.f20216t.getAbsolutePath(), options);
        C3169b.m15984a(this, this.f20216t);
        if (!C3156a.f13162s && !this.f20217u.m16040b().isEmpty()) {
            m8988O0(new C3148c(this.f20216t.getName(), C3175a.m15955c(this, this.f20216t), this.f20216t.getAbsolutePath(), this.f20216t.lastModified() / 1000, options.outWidth, options.outHeight, this.f20216t.length(), C3168a.m15985b(this.f20216t.getAbsolutePath()), options.outMimeType));
            return;
        }
        Intent intent = new Intent();
        C3148c c3148c = new C3148c(this.f20216t.getName(), C3175a.m15955c(this, this.f20216t), this.f20216t.getAbsolutePath(), this.f20216t.lastModified() / 1000, options.outWidth, options.outHeight, this.f20216t.length(), C3168a.m15985b(this.f20216t.getAbsolutePath()), options.outMimeType);
        c3148c.f13131k = C3156a.f13158o;
        this.f20220x.add(c3148c);
        intent.putParcelableArrayListExtra("keyOfEasyPhotosResult", this.f20220x);
        intent.putExtra("keyOfEasyPhotosResultSelectedOriginal", C3156a.f13158o);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: g1 */
    private void m8970g1() {
        C3148c m8982U0 = m8982U0(this.f20215T);
        if (m8982U0 == null) {
            Log.e("easyPhotos", "onCameraResultForQ() -》photo = null");
            return;
        }
        C3169b.m15984a(this, new File(m8982U0.f13123c));
        if (!C3156a.f13162s && !this.f20217u.m16040b().isEmpty()) {
            m8988O0(m8982U0);
            return;
        }
        Intent intent = new Intent();
        m8982U0.f13131k = C3156a.f13158o;
        this.f20220x.add(m8982U0);
        intent.putParcelableArrayListExtra("keyOfEasyPhotosResult", this.f20220x);
        intent.putExtra("keyOfEasyPhotosResultSelectedOriginal", C3156a.f13158o);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: h1 */
    private void m8969h1() {
        TextView textView;
        int i;
        if (!C3156a.f13155l) {
            return;
        }
        if (C3156a.f13158o) {
            textView = this.f20205J;
            i = C3129c.f12886b;
        } else if (C3156a.f13156m) {
            textView = this.f20205J;
            i = C3129c.f12887c;
        } else {
            textView = this.f20205J;
            i = C3129c.f12888d;
        }
        textView.setTextColor(C0464b.m25682b(this, i));
    }

    /* renamed from: j1 */
    private void m8967j1(int... iArr) {
        for (int i : iArr) {
            findViewById(i).setOnClickListener(this);
        }
    }

    /* renamed from: k1 */
    private void m8966k1(View... viewArr) {
        for (View view : viewArr) {
            view.setOnClickListener(this);
        }
    }

    /* renamed from: l1 */
    private void m8965l1() {
        if (C3155a.m16007j()) {
            if (this.f20203H.getVisibility() == 0) {
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f);
                scaleAnimation.setDuration(200L);
                this.f20203H.startAnimation(scaleAnimation);
            }
            this.f20203H.setVisibility(4);
            this.f20204I.setVisibility(4);
        } else {
            if (4 == this.f20203H.getVisibility()) {
                ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f);
                scaleAnimation2.setDuration(200L);
                this.f20203H.startAnimation(scaleAnimation2);
            }
            this.f20203H.setVisibility(0);
            this.f20204I.setVisibility(0);
        }
        this.f20203H.setText(getString(C3136j.f13010i, new Object[]{Integer.valueOf(C3155a.m16014c()), Integer.valueOf(C3156a.f13147d)}));
    }

    /* renamed from: m1 */
    private void m8964m1(boolean z) {
        AnimatorSet animatorSet;
        if (this.f20207L == null) {
            m8975b1();
        }
        if (z) {
            this.f20201D.setVisibility(0);
            animatorSet = this.f20207L;
        } else {
            animatorSet = this.f20206K;
        }
        animatorSet.start();
    }

    /* renamed from: n1 */
    public static void m8963n1(Activity activity, int i) {
        activity.startActivityForResult(new Intent(activity, EasyPhotosActivity.class), i);
    }

    /* renamed from: o1 */
    public static void m8962o1(Fragment fragment, int i) {
        fragment.startActivityForResult(new Intent(fragment.getActivity(), EasyPhotosActivity.class), i);
    }

    /* renamed from: p1 */
    public static void m8961p1(androidx.fragment.app.Fragment fragment, int i) {
        fragment.startActivityForResult(new Intent(fragment.getContext(), EasyPhotosActivity.class), i);
    }

    /* renamed from: q1 */
    private void m8960q1(int i) {
        int i2;
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) == null) {
            i2 = C3136j.f13005d;
        } else if (Build.VERSION.SDK_INT > 28) {
            Uri m8985R0 = m8985R0();
            this.f20215T = m8985R0;
            intent.putExtra("output", m8985R0);
            intent.addFlags(2);
            startActivityForResult(intent, i);
            return;
        } else {
            m8986Q0();
            File file = this.f20216t;
            if (file != null && file.exists()) {
                Parcelable m15955c = C3175a.m15955c(this, this.f20216t);
                intent.addFlags(1);
                intent.putExtra("output", m15955c);
                startActivityForResult(intent, i);
                return;
            }
            i2 = C3136j.f13003b;
        }
        Toast.makeText(this, i2, 0).show();
    }

    /* renamed from: r1 */
    private void m8959r1(int i) {
        this.f20208M = i;
        this.f20218v.clear();
        this.f20218v.addAll(this.f20217u.m16038d(i));
        if (C3156a.m16000c()) {
            this.f20218v.add(0, C3156a.f13150g);
        }
        if (C3156a.f13160q && !C3156a.m15999d()) {
            this.f20218v.add(C3156a.m16000c() ? 1 : 0, null);
        }
        this.f20222z.m8865f();
        this.f20221y.m24750m1(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: P0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m8987P0() {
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

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5256b.AbstractC5261e
    /* renamed from: S */
    public void mo8861S() {
        m8965l1();
    }

    /* renamed from: T0 */
    protected String[] m8983T0() {
        return C3156a.f13160q ? Build.VERSION.SDK_INT >= 16 ? new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"} : Build.VERSION.SDK_INT >= 16 ? new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5256b.AbstractC5261e
    /* renamed from: X */
    public void mo8860X() {
        m8976a1(11);
    }

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5252a.AbstractC5255c
    /* renamed from: a0 */
    public void mo8871a0(int i, int i2) {
        m8959r1(i2);
        m8964m1(false);
        this.f20202G.setText(this.f20217u.m16040b().get(i2).f13116a);
    }

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5256b.AbstractC5261e
    /* renamed from: b0 */
    public void mo8859b0(int i, int i2) {
        PreviewActivity.m8934e1(this, this.f20208M, i2);
    }

    /* renamed from: i1 */
    public void m8968i1() {
        LinearLayout linearLayout = this.f20211P;
        if (linearLayout == null) {
            return;
        }
        if (linearLayout.getVisibility() == 0) {
            this.f20211P.setVisibility(4);
            if (!C3156a.f13160q || !C3156a.m15999d()) {
                return;
            }
            this.f20209N.setVisibility(0);
            return;
        }
        this.f20211P.setVisibility(0);
        if (!C3156a.f13160q || !C3156a.m15999d()) {
            return;
        }
        this.f20209N.setVisibility(4);
    }

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5256b.AbstractC5261e
    /* renamed from: o */
    public void mo8858o(Integer num) {
        String string;
        if (num == null) {
            Toast.makeText(this, C3156a.m15997f() ? getString(C3136j.f13016o, new Object[]{Integer.valueOf(C3156a.f13147d)}) : C3156a.f13166w ? getString(C3136j.f13014m, new Object[]{Integer.valueOf(C3156a.f13147d)}) : getString(C3136j.f13015n, new Object[]{Integer.valueOf(C3156a.f13147d)}), 0).show();
            return;
        }
        int intValue = num.intValue();
        if (intValue == -2) {
            string = getString(C3136j.f13016o, new Object[]{Integer.valueOf(C3156a.f13149f)});
        } else if (intValue != -1) {
            return;
        } else {
            string = getString(C3136j.f13015n, new Object[]{Integer.valueOf(C3156a.f13148e)});
        }
        Toast.makeText(this, string, 0).show();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 14) {
            if (C3170a.m15982a(this, m8983T0())) {
                m8981V0();
            } else {
                this.f20212Q.setVisibility(0);
            }
        } else if (i2 != -1) {
            if (i2 != 0) {
                return;
            }
            if (11 != i) {
                if (13 != i) {
                    return;
                }
                m8969h1();
                return;
            }
            File file = this.f20216t;
            if (file != null && file.exists()) {
                this.f20216t.delete();
                this.f20216t = null;
            }
            if (!C3156a.f13162s) {
                return;
            }
            finish();
        } else if (11 == i) {
            if (Build.VERSION.SDK_INT > 28) {
                m8970g1();
                return;
            }
            File file2 = this.f20216t;
            if (file2 == null || !file2.exists()) {
                throw new RuntimeException("EasyPhotos拍照保存的图片不存在");
            }
            m8971f1();
        } else if (13 != i) {
            if (16 != i) {
                return;
            }
            m8988O0((C3148c) intent.getParcelableExtra("keyOfEasyPhotosResult"));
        } else if (intent.getBooleanExtra("keyOfPreviewClickDone", false)) {
            m8984S0();
        } else {
            this.f20222z.m8865f();
            m8969h1();
            m8965l1();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        RelativeLayout relativeLayout = this.f20201D;
        if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
            m8964m1(false);
            return;
        }
        LinearLayout linearLayout = this.f20211P;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            m8968i1();
            return;
        }
        C3143a c3143a = this.f20217u;
        if (c3143a != null) {
            c3143a.m16034h();
        }
        if (C3156a.m16000c()) {
            this.f20222z.m8864g();
        }
        if (C3156a.m16001b()) {
            this.f20200C.m8873e();
        }
        setResult(0);
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        boolean z = true;
        if (C3132f.f12943e0 == id || C3132f.f12952j == id) {
            if (8 != this.f20201D.getVisibility()) {
                z = false;
            }
            m8964m1(z);
        } else if (C3132f.f12933Z == id) {
            m8964m1(false);
        } else if (C3132f.f12954k == id) {
            onBackPressed();
        } else if (C3132f.f12953j0 == id) {
            m8984S0();
        } else {
            if (C3132f.f12951i0 == id) {
                if (C3155a.m16007j()) {
                    m8968i1();
                    return;
                }
                C3155a.m16005l();
                this.f20222z.m8865f();
                m8965l1();
            } else if (C3132f.f12959m0 == id) {
                if (!C3156a.f13156m) {
                    Toast.makeText(this, C3156a.f13157n, 0).show();
                    return;
                } else {
                    C3156a.f13158o = !C3156a.f13158o;
                    m8969h1();
                }
            } else if (C3132f.f12963o0 == id) {
                PreviewActivity.m8934e1(this, -1, 0);
                return;
            } else if (C3132f.f12942e == id) {
                m8976a1(11);
                return;
            } else if (C3132f.f12913F != id) {
                if (C3132f.f12965p0 != id) {
                    return;
                }
                m8968i1();
                PuzzleSelectorActivity.m8879R0(this);
                return;
            }
            m8968i1();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C3134h.f12984a);
        m8980W0();
        m8989N0();
        if (!C3156a.f13162s && C3156a.f13143A == null) {
            finish();
            return;
        }
        m8978Y0();
        if (C3170a.m15982a(this, m8983T0())) {
            m8981V0();
        } else {
            this.f20212Q.setVisibility(0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C3143a c3143a = this.f20217u;
        if (c3143a != null) {
            c3143a.m16034h();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.C0433a.AbstractC0436c
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        C3170a.m15981b(this, strArr, iArr, new C5229b());
    }
}
