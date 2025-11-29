package com.slzhibo.library.ui.view.widget.matisse.p022ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;
import android.support.p004v7.app.ActionBar;
import android.support.p004v7.app.AppCompatActivity;
import android.support.p004v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$attr;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumCollection;
import com.slzhibo.library.ui.view.widget.matisse.internal.p021ui.MediaSelectionFragment;
import com.slzhibo.library.ui.view.widget.matisse.internal.p021ui.SelectedPreviewActivity;
import com.slzhibo.library.ui.view.widget.matisse.internal.p021ui.adapter.AlbumMediaAdapter;
import com.slzhibo.library.ui.view.widget.matisse.internal.p021ui.widget.CheckRadioView;
import com.slzhibo.library.ui.view.widget.matisse.internal.p021ui.widget.IncapableDialog;
import java.util.ArrayList;
import java.util.Iterator;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.CaptureStrategy;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.model.SelectedItemCollection;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumsAdapter;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.AlbumsSpinner;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.C5919c;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.MediaStoreCompat;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils;
import p067e.slzhibo.library.ui.view.widget.matisse.listener.OnCheckedListener;
import p067e.slzhibo.library.ui.view.widget.matisse.listener.OnSelectedListener;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.ui.MatisseActivity */
/* loaded from: classes2.dex */
public class MatisseActivity extends AppCompatActivity implements AlbumCollection.AbstractC2920a, AdapterView.OnItemSelectedListener, MediaSelectionFragment.AbstractC2924a, View.OnClickListener, AlbumMediaAdapter.AbstractC2929c, AlbumMediaAdapter.AbstractC2931e, AlbumMediaAdapter.AbstractC2932f {

    /* renamed from: c */
    public MediaStoreCompat f8975c;

    /* renamed from: e */
    public SelectionSpec f8977e;

    /* renamed from: f */
    public AlbumsSpinner f8978f;

    /* renamed from: g */
    public AlbumsAdapter f8979g;

    /* renamed from: h */
    public TextView f8980h;

    /* renamed from: i */
    public TextView f8981i;

    /* renamed from: j */
    public View f8982j;

    /* renamed from: k */
    public View f8983k;

    /* renamed from: l */
    public LinearLayout f8984l;

    /* renamed from: m */
    public CheckRadioView f8985m;

    /* renamed from: n */
    public boolean f8986n;

    /* renamed from: b */
    public final AlbumCollection f8974b = new AlbumCollection();

    /* renamed from: d */
    public SelectedItemCollection f8976d = new SelectedItemCollection(this);

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.ui.MatisseActivity$a */
    /* loaded from: classes2.dex */
    public class RunnableC2937a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Cursor f8987b;

        public RunnableC2937a(Cursor cursor) {
            this.f8987b = cursor;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8987b.moveToPosition(MatisseActivity.this.f8974b.m13783a());
            AlbumsSpinner aVar = MatisseActivity.this.f8978f;
            MatisseActivity matisseActivity = MatisseActivity.this;
            aVar.m1999b(matisseActivity, matisseActivity.f8974b.m13783a());
            Album a = Album.m13804a(this.f8987b);
            if (a.m13799r() && SelectionSpec.m2024g().f19716k) {
                a.m13803n();
            }
            MatisseActivity.this.m13718a(a);
        }
    }

    /* renamed from: B */
    public final void m13721B() {
        int d = this.f8976d.m2013d();
        if (d == 0) {
            this.f8980h.setEnabled(false);
            this.f8981i.setEnabled(false);
            this.f8981i.setText(getString(R$string.fq_matisse_button_sure_default));
        } else if (d != 1 || !this.f8977e.m2026e()) {
            this.f8980h.setEnabled(true);
            this.f8981i.setEnabled(true);
            this.f8981i.setText(getString(R$string.fq_matisse_button_sure, new Object[]{Integer.valueOf(d)}));
        } else {
            this.f8980h.setEnabled(true);
            this.f8981i.setText(R$string.fq_matisse_button_sure_default);
            this.f8981i.setEnabled(true);
        }
        if (this.f8977e.f19724s) {
            this.f8984l.setVisibility(0);
            m13720C();
            return;
        }
        this.f8984l.setVisibility(4);
    }

    /* renamed from: C */
    public final void m13720C() {
        this.f8985m.setChecked(this.f8986n);
        if (m13709z() > 0 && this.f8986n) {
            IncapableDialog.m13732a("", getString(R$string.fq_matisse_error_over_original_size, new Object[]{Integer.valueOf(this.f8977e.f19726u)})).show(getSupportFragmentManager(), IncapableDialog.class.getName());
            this.f8985m.setChecked(false);
            this.f8986n = false;
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.adapter.AlbumMediaAdapter.AbstractC2929c
    /* renamed from: K */
    public void mo13719K() {
        m13721B();
        OnSelectedListener cVar = this.f8977e.f19723r;
        if (cVar != null) {
            cVar.m1972a(this.f8976d.m2015c(), this.f8976d.m2018b());
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.model.AlbumCollection.AbstractC2920a
    /* renamed from: n */
    public void mo13712n() {
        this.f8979g.swapCursor(null);
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 23) {
                Bundle bundleExtra = intent.getBundleExtra("extra_result_bundle");
                ArrayList<Item> parcelableArrayList = bundleExtra.getParcelableArrayList("state_selection");
                this.f8986n = intent.getBooleanExtra("extra_result_original_enable", false);
                int i3 = bundleExtra.getInt("state_collection_type", 0);
                if (intent.getBooleanExtra("extra_result_apply", false)) {
                    Intent intent2 = new Intent();
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                    ArrayList<String> arrayList2 = new ArrayList<>();
                    if (parcelableArrayList != null) {
                        Iterator<Item> it = parcelableArrayList.iterator();
                        while (it.hasNext()) {
                            Item next = it.next();
                            arrayList.add(next.m13796n());
                            arrayList2.add(C5919c.m1989a(this, next.m13796n()));
                        }
                    }
                    intent2.putParcelableArrayListExtra("extra_result_selection", arrayList);
                    intent2.putStringArrayListExtra("extra_result_selection_path", arrayList2);
                    intent2.putExtra("extra_result_original_enable", this.f8986n);
                    setResult(-1, intent2);
                    finish();
                    return;
                }
                this.f8976d.m2019a(parcelableArrayList, i3);
                Fragment findFragmentByTag = getSupportFragmentManager().findFragmentByTag(MediaSelectionFragment.class.getSimpleName());
                if (findFragmentByTag instanceof MediaSelectionFragment) {
                    ((MediaSelectionFragment) findFragmentByTag).m13757q();
                }
                m13721B();
            } else if (i == 24) {
                Uri c = this.f8975c.m1990c();
                String b = this.f8975c.m1991b();
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                arrayList3.add(c);
                ArrayList<String> arrayList4 = new ArrayList<>();
                arrayList4.add(b);
                Intent intent3 = new Intent();
                intent3.putParcelableArrayListExtra("extra_result_selection", arrayList3);
                intent3.putStringArrayListExtra("extra_result_selection_path", arrayList4);
                setResult(-1, intent3);
                if (Build.VERSION.SDK_INT < 21) {
                    revokeUriPermission(c, 3);
                }
                finish();
            }
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0);
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.button_preview) {
            Intent intent = new Intent(this, SelectedPreviewActivity.class);
            intent.putExtra("extra_default_bundle", this.f8976d.m2009f());
            intent.putExtra("extra_result_original_enable", this.f8986n);
            startActivityForResult(intent, 23);
        } else if (view.getId() == R$id.button_apply) {
            Intent intent2 = new Intent();
            intent2.putParcelableArrayListExtra("extra_result_selection", (ArrayList) this.f8976d.m2015c());
            intent2.putStringArrayListExtra("extra_result_selection_path", (ArrayList) this.f8976d.m2018b());
            intent2.putExtra("extra_result_original_enable", this.f8986n);
            setResult(-1, intent2);
            finish();
        } else if (view.getId() == R$id.originalLayout) {
            int z = m13709z();
            if (z > 0) {
                IncapableDialog.m13732a("", getString(R$string.fq_matisse_error_over_original_count, new Object[]{Integer.valueOf(z), Integer.valueOf(this.f8977e.f19726u)})).show(getSupportFragmentManager(), IncapableDialog.class.getName());
                return;
            }
            this.f8986n = !this.f8986n;
            this.f8985m.setChecked(this.f8986n);
            OnCheckedListener aVar = this.f8977e.f19727v;
            if (aVar != null) {
                aVar.m1974a(this.f8986n);
            }
        }
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        this.f8977e = SelectionSpec.m2024g();
        setTheme(this.f8977e.f19709d);
        super.onCreate(bundle);
        if (!this.f8977e.f19722q) {
            setResult(0);
            finish();
            return;
        }
        setContentView(R$layout.fq_matisse_activity_matisse);
        if (this.f8977e.m2030a()) {
            setRequestedOrientation(this.f8977e.f19710e);
        }
        if (this.f8977e.f19716k) {
            this.f8975c = new MediaStoreCompat(this);
            CaptureStrategy aVar = this.f8977e.f19717l;
            if (aVar != null) {
                this.f8975c.m1992a(aVar);
            } else {
                throw new RuntimeException("Don't forget to set CaptureStrategy.");
            }
        }
        Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        supportActionBar.setDisplayShowTitleEnabled(false);
        supportActionBar.setDisplayHomeAsUpEnabled(true);
        Drawable navigationIcon = toolbar.getNavigationIcon();
        TypedArray obtainStyledAttributes = getTheme().obtainStyledAttributes(new int[]{R$attr.fq_album_element_color});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        navigationIcon.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        this.f8980h = (TextView) findViewById(R$id.button_preview);
        this.f8981i = (TextView) findViewById(R$id.button_apply);
        this.f8980h.setOnClickListener(this);
        this.f8981i.setOnClickListener(this);
        this.f8982j = findViewById(R$id.container);
        this.f8983k = findViewById(R$id.empty_view);
        this.f8984l = (LinearLayout) findViewById(R$id.originalLayout);
        this.f8985m = (CheckRadioView) findViewById(R$id.original);
        this.f8984l.setOnClickListener(this);
        this.f8976d.m2021a(bundle);
        if (bundle != null) {
            this.f8986n = bundle.getBoolean("checkState");
        }
        m13721B();
        this.f8979g = new AlbumsAdapter(this, null, false);
        this.f8978f = new AlbumsSpinner(this);
        this.f8978f.setOnItemSelectedListener(this);
        this.f8978f.m2002a((TextView) findViewById(R$id.selected_album));
        this.f8978f.m2004a(findViewById(R$id.toolbar));
        this.f8978f.m2003a(this.f8979g);
        this.f8974b.m13780a(this, this);
        this.f8974b.m13781a(bundle);
        this.f8974b.m13778b();
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f8974b.m13776c();
        SelectionSpec cVar = this.f8977e;
        cVar.f19727v = null;
        cVar.f19723r = null;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        this.f8974b.m13782a(i);
        this.f8979g.getCursor().moveToPosition(i);
        Album a = Album.m13804a(this.f8979g.getCursor());
        if (a.m13799r() && SelectionSpec.m2024g().f19716k) {
            a.m13803n();
        }
        m13718a(a);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f8976d.m2017b(bundle);
        this.f8974b.m13777b(bundle);
        bundle.putBoolean("checkState", this.f8986n);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.MediaSelectionFragment.AbstractC2924a
    /* renamed from: s */
    public SelectedItemCollection mo13711s() {
        return this.f8976d;
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.adapter.AlbumMediaAdapter.AbstractC2932f
    /* renamed from: y */
    public void mo13710y() {
        MediaStoreCompat bVar = this.f8975c;
        if (bVar != null) {
            bVar.m1993a(this, 24);
        }
    }

    /* renamed from: z */
    public final int m13709z() {
        int d = this.f8976d.m2013d();
        int i = 0;
        for (int i2 = 0; i2 < d; i2++) {
            Item item = this.f8976d.m2022a().get(i2);
            if (item.m13793q() && PhotoMetadataUtils.m1984a(item.f8882e) > this.f8977e.f19726u) {
                i++;
            }
        }
        return i;
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.model.AlbumCollection.AbstractC2920a
    /* renamed from: b */
    public void mo13714b(Cursor cursor) {
        this.f8979g.swapCursor(cursor);
        new Handler(Looper.getMainLooper()).post(new RunnableC2937a(cursor));
    }

    /* renamed from: a */
    public final void m13718a(Album album) {
        if (!album.m13799r() || !album.m13798s()) {
            this.f8982j.setVisibility(0);
            this.f8983k.setVisibility(8);
            getSupportFragmentManager().beginTransaction().replace(R$id.container, MediaSelectionFragment.m13758a(album), MediaSelectionFragment.class.getSimpleName()).commitAllowingStateLoss();
            return;
        }
        this.f8982j.setVisibility(8);
        this.f8983k.setVisibility(0);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.adapter.AlbumMediaAdapter.AbstractC2931e
    @SuppressLint({"WrongConstant"})
    /* renamed from: a */
    public void mo13717a(Album album, Item item, int i) {
        Uri n = item.m13796n();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(n);
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add(C5919c.m1989a(this, n));
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("extra_result_selection", arrayList);
        intent.putStringArrayListExtra("extra_result_selection_path", arrayList2);
        setResult(-1, intent);
        if (Build.VERSION.SDK_INT < 21) {
            revokeUriPermission(n, 3);
        }
        finish();
    }
}
