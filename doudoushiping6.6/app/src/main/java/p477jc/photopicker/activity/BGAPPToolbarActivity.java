package p477jc.photopicker.activity;

import android.os.Bundle;
import android.support.annotation.AbstractC0203aa;
import android.support.p022v7.app.AppCompatActivity;
import android.support.p022v7.widget.Toolbar;
import android.support.p022v7.widget.ViewStubCompat;
import android.view.MenuItem;
import android.widget.RelativeLayout;
import co.tinode.tinodesdk.C1908R;

/* renamed from: jc.photopicker.activity.BGAPPToolbarActivity */
/* loaded from: classes.dex */
public abstract class BGAPPToolbarActivity extends AppCompatActivity {
    protected String TAG;
    protected Toolbar mToolbar;

    protected abstract void initView(Bundle bundle);

    protected abstract void processLogic(Bundle bundle);

    protected abstract void setListener();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.TAG = getClass().getSimpleName();
        initView(bundle);
        setListener();
        processLogic(bundle);
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.app.Activity
    public void setContentView(@AbstractC0203aa int i) {
        super.setContentView(C1908R.C1912layout.jccore_bga_pp_toolbar_viewstub);
        this.mToolbar = (Toolbar) findViewById(C1908R.C1911id.toolbar);
        setSupportActionBar(this.mToolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        ViewStubCompat viewStubCompat = (ViewStubCompat) findViewById(C1908R.C1911id.viewStub);
        ((RelativeLayout.LayoutParams) viewStubCompat.getLayoutParams()).addRule(3, C1908R.C1911id.toolbar);
        viewStubCompat.setLayoutResource(i);
        viewStubCompat.inflate();
    }

    public void setNoLinearContentView(@AbstractC0203aa int i) {
        super.setContentView(C1908R.C1912layout.jccore_bga_pp_toolbar_viewstub);
        this.mToolbar = (Toolbar) findViewById(C1908R.C1911id.toolbar);
        setSupportActionBar(this.mToolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        ViewStubCompat viewStubCompat = (ViewStubCompat) findViewById(C1908R.C1911id.viewStub);
        viewStubCompat.setLayoutResource(i);
        viewStubCompat.inflate();
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        getSupportActionBar().setTitle(charSequence);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }
}
