package com.zhihu.matisse.p457ui;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p022v7.app.AppCompatActivity;
import android.support.p022v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;
import com.zhihu.matisse.C17369R;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.entity.C17402c;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.model.AlbumCollection;
import com.zhihu.matisse.internal.model.C17407a;
import com.zhihu.matisse.internal.p455a.C17389c;
import com.zhihu.matisse.internal.p455a.C17390d;
import com.zhihu.matisse.internal.p456ui.AlbumPreviewActivity;
import com.zhihu.matisse.internal.p456ui.MediaSelectionFragment;
import com.zhihu.matisse.internal.p456ui.SelectedPreviewActivity;
import com.zhihu.matisse.internal.p456ui.adapter.AlbumMediaAdapter;
import com.zhihu.matisse.internal.p456ui.adapter.C17418a;
import com.zhihu.matisse.internal.p456ui.widget.C17425a;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.zhihu.matisse.ui.MatisseActivity */
/* loaded from: classes5.dex */
public class MatisseActivity extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemSelectedListener, AlbumCollection.AbstractC17405a, MediaSelectionFragment.AbstractC17409a, AlbumMediaAdapter.AbstractC17413b, AlbumMediaAdapter.AbstractC17415d, AlbumMediaAdapter.AbstractC17416e {

    /* renamed from: a */
    public static final String f55462a = "extra_result_selection";

    /* renamed from: b */
    public static final String f55463b = "extra_result_selection_path";

    /* renamed from: c */
    public static final String f55464c = "extra_result_selection_bundle";

    /* renamed from: d */
    private static final int f55465d = 23;

    /* renamed from: e */
    private static final int f55466e = 24;

    /* renamed from: f */
    private static final int f55467f = 25;

    /* renamed from: h */
    private C17389c f55469h;

    /* renamed from: j */
    private C17402c f55471j;

    /* renamed from: k */
    private C17425a f55472k;

    /* renamed from: l */
    private C17418a f55473l;

    /* renamed from: m */
    private TextView f55474m;

    /* renamed from: n */
    private TextView f55475n;

    /* renamed from: o */
    private ImageView f55476o;

    /* renamed from: p */
    private View f55477p;

    /* renamed from: q */
    private View f55478q;

    /* renamed from: g */
    private final AlbumCollection f55468g = new AlbumCollection();

    /* renamed from: i */
    private C17407a f55470i = new C17407a(this);

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        this.f55471j = C17402c.m18420a();
        setTheme(this.f55471j.f55256d);
        super.onCreate(bundle);
        getWindow().getDecorView().setSystemUiVisibility(8192);
        setContentView(C17369R.C17373layout.activity_matisse);
        if (this.f55471j.m18417d()) {
            setRequestedOrientation(this.f55471j.f55257e);
        }
        if (this.f55471j.f55263k) {
            this.f55469h = new C17389c(this);
            if (this.f55471j.f55264l != null) {
                this.f55469h.m18491a(this.f55471j.f55264l);
            } else {
                throw new RuntimeException("Don't forget to set CaptureStrategy.");
            }
        }
        setSupportActionBar((Toolbar) findViewById(C17369R.C17372id.toolbar));
        getSupportActionBar().setTitle("");
        this.f55474m = (TextView) findViewById(C17369R.C17372id.button_preview);
        this.f55475n = (TextView) findViewById(C17369R.C17372id.button_apply);
        this.f55476o = (ImageView) findViewById(C17369R.C17372id.close);
        this.f55474m.setOnClickListener(this);
        this.f55475n.setOnClickListener(this);
        this.f55476o.setOnClickListener(this);
        this.f55477p = findViewById(C17369R.C17372id.container);
        this.f55478q = findViewById(C17369R.C17372id.empty_view);
        this.f55470i.m18392a(bundle);
        m18287c();
        this.f55473l = new C17418a((Context) this, (Cursor) null, false);
        this.f55472k = new C17425a(this);
        this.f55472k.setOnItemSelectedListener(this);
        this.f55472k.m18306a((TextView) findViewById(C17369R.C17372id.selected_album));
        this.f55472k.m18308a(findViewById(C17369R.C17372id.toolbar));
        this.f55472k.m18307a(this.f55473l);
        this.f55468g.m18403a(this, this);
        this.f55468g.m18404a(bundle);
        this.f55468g.m18401b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f55470i.m18387b(bundle);
        this.f55468g.m18400b(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f55468g.m18406a();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0);
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            String stringExtra = intent != null ? intent.getStringExtra("extra_result_bundle") : "";
            if (i == 23) {
                if ("".equals(stringExtra) || stringExtra == null) {
                    Bundle bundleExtra = intent.getBundleExtra("extra_result_bundle");
                    ArrayList<Item> parcelableArrayList = bundleExtra.getParcelableArrayList("state_selection");
                    int i3 = bundleExtra.getInt("state_collection_type", 0);
                    if (intent.getBooleanExtra("extra_result_apply", false)) {
                        Intent intent2 = new Intent();
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                        ArrayList<String> arrayList2 = new ArrayList<>();
                        if (parcelableArrayList != null) {
                            Iterator<Item> it2 = parcelableArrayList.iterator();
                            while (it2.hasNext()) {
                                Item next = it2.next();
                                arrayList.add(next.m18429a());
                                arrayList2.add(C17390d.m18488a(this, next.m18429a()));
                            }
                        }
                        intent2.putParcelableArrayListExtra("extra_result_selection", arrayList);
                        intent2.putStringArrayListExtra("extra_result_selection_path", arrayList2);
                        intent2.putExtra(f55464c, this.f55471j.f55269q);
                        setResult(-1, intent2);
                        finish();
                        return;
                    }
                    this.f55470i.m18390a(parcelableArrayList, i3);
                    Fragment findFragmentByTag = getSupportFragmentManager().findFragmentByTag(MediaSelectionFragment.class.getSimpleName());
                    if (findFragmentByTag instanceof MediaSelectionFragment) {
                        ((MediaSelectionFragment) findFragmentByTag).m18363b();
                    }
                    m18287c();
                    return;
                }
                m18290a(stringExtra);
            } else if (i == 24) {
                Uri a = this.f55469h.m18494a();
                String b = this.f55469h.m18490b();
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                arrayList3.add(a);
                ArrayList<String> arrayList4 = new ArrayList<>();
                arrayList4.add(b);
                if (this.f55471j.f55259g > 1 || !this.f55471j.f55272t) {
                    Intent intent3 = new Intent();
                    intent3.putParcelableArrayListExtra("extra_result_selection", arrayList3);
                    intent3.putStringArrayListExtra("extra_result_selection_path", arrayList4);
                    intent3.putExtra(f55464c, this.f55471j.f55269q);
                    setResult(-1, intent3);
                    if (Build.VERSION.SDK_INT < 21) {
                        revokeUriPermission(a, 3);
                    }
                    finish();
                    return;
                }
                Intent intent4 = new Intent(this, ImageCropActivity.class);
                intent4.putExtra("extra_result_selection_path", arrayList4.get(0));
                startActivityForResult(intent4, 25);
            } else if (i == 25) {
                m18290a(stringExtra);
            }
        }
    }

    /* renamed from: a */
    private void m18290a(String str) {
        Intent intent = new Intent();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add(str);
        intent.putParcelableArrayListExtra("extra_result_selection", arrayList);
        intent.putStringArrayListExtra("extra_result_selection_path", arrayList2);
        intent.putExtra(f55464c, this.f55471j.f55269q);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: c */
    private void m18287c() {
        int i = this.f55470i.m18375i();
        if (i == 0) {
            this.f55474m.setEnabled(false);
            this.f55475n.setEnabled(false);
            this.f55475n.setText(getString(C17369R.string.button_apply_default));
        } else if (i != 1 || !this.f55471j.m18418c()) {
            this.f55474m.setEnabled(true);
            this.f55475n.setEnabled(true);
            this.f55475n.setText(getString(C17369R.string.button_apply, new Object[]{Integer.valueOf(i)}));
        } else {
            this.f55474m.setEnabled(true);
            this.f55475n.setText(C17369R.string.button_apply_default);
            this.f55475n.setEnabled(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C17369R.C17372id.button_preview) {
            Intent intent = new Intent(this, SelectedPreviewActivity.class);
            intent.putExtra("extra_default_bundle", this.f55470i.m18393a());
            startActivityForResult(intent, 23);
        } else if (view.getId() == C17369R.C17372id.button_apply) {
            ArrayList<? extends Parcelable> arrayList = (ArrayList) this.f55470i.m18383d();
            ArrayList<String> arrayList2 = (ArrayList) this.f55470i.m18381e();
            if (this.f55471j.f55259g > 1 || !this.f55471j.f55272t || !this.f55470i.m18385c().get(0).m18426c()) {
                Intent intent2 = new Intent();
                intent2.putParcelableArrayListExtra("extra_result_selection", arrayList);
                intent2.putStringArrayListExtra("extra_result_selection_path", arrayList2);
                intent2.putExtra(f55464c, this.f55471j.f55269q);
                setResult(-1, intent2);
                finish();
                return;
            }
            Intent intent3 = new Intent(this, ImageCropActivity.class);
            intent3.putExtra("extra_result_selection_path", arrayList2.get(0));
            startActivityForResult(intent3, 25);
        } else if (view.getId() == C17369R.C17372id.close) {
            finish();
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        this.f55468g.m18405a(i);
        this.f55473l.getCursor().moveToPosition(i);
        Album a = Album.m18437a(this.f55473l.getCursor());
        if (a.m18433e() && C17402c.m18420a().f55263k) {
            a.m18434d();
        }
        m18294a(a);
    }

    @Override // com.zhihu.matisse.internal.model.AlbumCollection.AbstractC17405a
    /* renamed from: a */
    public void mo18295a(final Cursor cursor) {
        this.f55473l.swapCursor(cursor);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.zhihu.matisse.ui.MatisseActivity.1
            @Override // java.lang.Runnable
            public void run() {
                cursor.moveToPosition(MatisseActivity.this.f55468g.m18399c());
                C17425a aVar = MatisseActivity.this.f55472k;
                MatisseActivity matisseActivity = MatisseActivity.this;
                aVar.m18309a(matisseActivity, matisseActivity.f55468g.m18399c());
                Album a = Album.m18437a(cursor);
                if (a.m18433e() && C17402c.m18420a().f55263k) {
                    a.m18434d();
                }
                MatisseActivity.this.m18294a(a);
            }
        });
    }

    @Override // com.zhihu.matisse.internal.model.AlbumCollection.AbstractC17405a
    /* renamed from: a */
    public void mo18296a() {
        this.f55473l.swapCursor(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18294a(Album album) {
        if (!album.m18433e() || !album.m18432f()) {
            this.f55477p.setVisibility(0);
            this.f55478q.setVisibility(8);
            getSupportFragmentManager().beginTransaction().replace(C17369R.C17372id.container, MediaSelectionFragment.m18364a(album), MediaSelectionFragment.class.getSimpleName()).commitAllowingStateLoss();
            return;
        }
        this.f55477p.setVisibility(8);
        this.f55478q.setVisibility(0);
    }

    @Override // com.zhihu.matisse.internal.p456ui.adapter.AlbumMediaAdapter.AbstractC17413b
    /* renamed from: d */
    public void mo18286d() {
        m18287c();
    }

    @Override // com.zhihu.matisse.internal.p456ui.adapter.AlbumMediaAdapter.AbstractC17415d
    /* renamed from: a */
    public void mo18293a(Album album, Item item, int i) {
        Intent intent = new Intent(this, AlbumPreviewActivity.class);
        intent.putExtra("extra_album", album);
        intent.putExtra("extra_item", item);
        intent.putExtra("extra_default_bundle", this.f55470i.m18393a());
        startActivityForResult(intent, 23);
    }

    @Override // com.zhihu.matisse.internal.p456ui.MediaSelectionFragment.AbstractC17409a
    /* renamed from: b */
    public C17407a mo18289b() {
        return this.f55470i;
    }

    @Override // com.zhihu.matisse.internal.p456ui.adapter.AlbumMediaAdapter.AbstractC17416e
    public void capture() {
        if (this.f55471j.f55271s != null) {
            this.f55471j.f55271s.capture();
        }
        C17389c cVar = this.f55469h;
        if (cVar != null) {
            cVar.m18492a(this, 24);
        }
    }
}
