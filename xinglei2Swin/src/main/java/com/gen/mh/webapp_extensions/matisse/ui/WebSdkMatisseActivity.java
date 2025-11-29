package com.gen.mh.webapp_extensions.matisse.ui;

import android.content.Intent;
import android.database.Cursor;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.alipay.sdk.util.l;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.matisse.internal.entity.Album;
import com.gen.mh.webapp_extensions.matisse.internal.entity.Item;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapp_extensions.matisse.internal.model.AlbumCollection;
import com.gen.mh.webapp_extensions.matisse.internal.model.AlbumCollection$AlbumCallbacks;
import com.gen.mh.webapp_extensions.matisse.internal.model.SelectedItemCollection;
import com.gen.mh.webapp_extensions.matisse.internal.ui.AlbumPreviewActivity;
import com.gen.mh.webapp_extensions.matisse.internal.ui.MediaSelectionFragment;
import com.gen.mh.webapp_extensions.matisse.internal.ui.MediaSelectionFragment$SelectionProvider;
import com.gen.mh.webapp_extensions.matisse.internal.ui.SelectedPreviewActivity;
import com.gen.mh.webapp_extensions.matisse.internal.ui.adapter.AlbumMediaAdapter$CheckStateListener;
import com.gen.mh.webapp_extensions.matisse.internal.ui.adapter.AlbumMediaAdapter$OnMediaClickListener;
import com.gen.mh.webapp_extensions.matisse.internal.ui.adapter.AlbumMediaAdapter$OnPhotoCapture;
import com.gen.mh.webapp_extensions.matisse.internal.ui.adapter.AlbumsAdapter;
import com.gen.mh.webapp_extensions.matisse.internal.ui.widget.AlbumsSpinner;
import com.gen.mh.webapp_extensions.matisse.internal.ui.widget.CheckRadioView;
import com.gen.mh.webapp_extensions.matisse.internal.ui.widget.IncapableDialog;
import com.gen.mh.webapp_extensions.matisse.internal.utils.MediaStoreCompat;
import com.gen.mh.webapp_extensions.matisse.internal.utils.PathUtils;
import com.gen.mh.webapp_extensions.matisse.internal.utils.PhotoMetadataUtils;
import com.gen.mh.webapp_extensions.matisse.listener.OnSelectedListener;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import java.util.ArrayList;

public class WebSdkMatisseActivity extends AppCompatActivity implements OnClickListener, OnItemSelectedListener, AlbumCollection$AlbumCallbacks, MediaSelectionFragment$SelectionProvider, AlbumMediaAdapter$CheckStateListener, AlbumMediaAdapter$OnMediaClickListener, AlbumMediaAdapter$OnPhotoCapture {
    public static final String CHECK_STATE = "checkState";
    public static final String EXTRA_RESULT_ORIGINAL_ENABLE = "extra_result_original_enable";
    public static final String EXTRA_RESULT_SELECTION = "extra_result_selection";
    public static final String EXTRA_RESULT_SELECTION_PATH = "extra_result_selection_path";
    public static final String PHOTO_PATH = "photo_path";
    private static final int REQUEST_CODE_CAPTURE = 24;
    private static final int REQUEST_CODE_PREVIEW = 23;
    private final AlbumCollection mAlbumCollection = new AlbumCollection();
    private AlbumsAdapter mAlbumsAdapter;
    private AlbumsSpinner mAlbumsSpinner;
    private TextView mButtonApply;
    private TextView mButtonBack;
    private TextView mButtonPreview;
    private View mContainer;
    private View mEmptyView;
    private MediaStoreCompat mMediaStoreCompat;
    private CheckRadioView mOriginal;
    private boolean mOriginalEnable;
    private LinearLayout mOriginalLayout;
    private SelectedItemCollection mSelectedCollection = new SelectedItemCollection(this);
    private SelectionSpec mSpec;

    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    protected void onCreate(@Nullable Bundle bundle) {
        this.mSpec = SelectionSpec.getInstance();
        setTheme(this.mSpec.themeId);
        requestWindowFeature(1);
        super.onCreate(bundle);
        Window window = getWindow();
        if (VERSION.SDK_INT >= 19) {
            window.addFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
        }
        if (this.mSpec.hasInited) {
            setContentView(R.layout.activity_web_sdk_matisse);
            if (this.mSpec.needOrientationRestriction()) {
                setRequestedOrientation(this.mSpec.orientation);
            }
            if (this.mSpec.capture) {
                this.mMediaStoreCompat = new MediaStoreCompat(this, getIntent().getStringExtra(PHOTO_PATH));
                this.mMediaStoreCompat.setCaptureStrategy(this.mSpec.captureStrategy);
            }
            this.mButtonPreview = (TextView) findViewById(R.id.button_preview);
            this.mButtonApply = (TextView) findViewById(R.id.button_apply);
            this.mButtonBack = (TextView) findViewById(R.id.button_back);
            this.mButtonPreview.setOnClickListener(this);
            this.mButtonApply.setOnClickListener(this);
            this.mContainer = findViewById(R.id.container);
            this.mEmptyView = findViewById(R.id.empty_view);
            this.mOriginalLayout = (LinearLayout) findViewById(R.id.originalLayout);
            this.mOriginal = (CheckRadioView) findViewById(R.id.original);
            this.mOriginalLayout.setOnClickListener(this);
            this.mButtonBack.setOnClickListener(this);
            this.mSelectedCollection.onCreate(bundle);
            if (bundle != null) {
                this.mOriginalEnable = bundle.getBoolean("checkState");
            }
            updateBottomToolbar();
            this.mAlbumsAdapter = new AlbumsAdapter(this, null, false);
            this.mAlbumsSpinner = new AlbumsSpinner(this);
            this.mAlbumsSpinner.setOnItemSelectedListener(this);
            this.mAlbumsSpinner.setSelectedTextView((TextView) findViewById(R.id.selected_album));
            this.mAlbumsSpinner.setPopupAnchorView(findViewById(R.id.bottom_toolbar));
            this.mAlbumsSpinner.setAdapter(this.mAlbumsAdapter);
            this.mAlbumCollection.onCreate(this, this);
            this.mAlbumCollection.onRestoreInstanceState(bundle);
            this.mAlbumCollection.loadAlbums();
            return;
        }
        setResult(0);
        finish();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.mSelectedCollection.onSaveInstanceState(bundle);
        this.mAlbumCollection.onSaveInstanceState(bundle);
        bundle.putBoolean("checkState", this.mOriginalEnable);
    }

    protected void onDestroy() {
        super.onDestroy();
        this.mAlbumCollection.onDestroy();
        SelectionSpec selectionSpec = this.mSpec;
        selectionSpec.onCheckedListener = null;
        selectionSpec.onSelectedListener = null;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    public void onBackPressed() {
        setResult(0);
        super.onBackPressed();
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("requestCode");
        stringBuilder.append(i);
        stringBuilder.append(" resultCode");
        stringBuilder.append(i2);
        Log.e(l.c, stringBuilder.toString());
        if (i2 == -1) {
            String str = "extra_result_selection_path";
            String str2 = "extra_result_selection";
            if (i == 23) {
                i = intent.getBundleExtra("extra_result_bundle");
                i2 = i.getParcelableArrayList("state_selection");
                String str3 = "extra_result_original_enable";
                this.mOriginalEnable = intent.getBooleanExtra(str3, false);
                i = i.getInt("state_collection_type", 0);
                if (intent.getBooleanExtra("extra_result_apply", false) != null) {
                    i = new Intent();
                    intent = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    if (i2 != 0) {
                        i2 = i2.iterator();
                        while (i2.hasNext()) {
                            Item item = (Item) i2.next();
                            intent.add(item.getContentUri());
                            arrayList.add(PathUtils.getPath(this, item.getContentUri()));
                        }
                    }
                    i.putParcelableArrayListExtra(str2, intent);
                    i.putStringArrayListExtra(str, arrayList);
                    i.putExtra(str3, this.mOriginalEnable);
                    setResult(-1, i);
                    finish();
                } else {
                    this.mSelectedCollection.overwrite(i2, i);
                    i = getSupportFragmentManager().findFragmentByTag(MediaSelectionFragment.class.getSimpleName());
                    if ((i instanceof MediaSelectionFragment) != 0) {
                        ((MediaSelectionFragment) i).refreshMediaGrid();
                    }
                    updateBottomToolbar();
                }
            } else if (i == 24) {
                i = this.mMediaStoreCompat.getCurrentPhotoUri();
                i2 = this.mMediaStoreCompat.getCurrentPhotoPath();
                intent = new ArrayList();
                intent.add(i);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(i2);
                i2 = new Intent();
                i2.putParcelableArrayListExtra(str2, intent);
                i2.putStringArrayListExtra(str, arrayList2);
                setResult(-1, i2);
                if (VERSION.SDK_INT < 21) {
                    revokeUriPermission(i, 3);
                }
                finish();
            }
        }
    }

    private void updateBottomToolbar() {
        int count = this.mSelectedCollection.count();
        if (count == 0) {
            this.mButtonPreview.setEnabled(false);
            this.mButtonApply.setEnabled(false);
            this.mButtonApply.setText(getString(R.string.button_sure_default));
        } else if (count == 1 && this.mSpec.singleSelectionModeEnabled()) {
            this.mButtonPreview.setEnabled(true);
            this.mButtonApply.setText(R.string.button_sure_default);
            this.mButtonApply.setEnabled(true);
        } else {
            this.mButtonPreview.setEnabled(true);
            this.mButtonApply.setEnabled(true);
            this.mButtonApply.setText(getString(R.string.button_sure, new Object[]{Integer.valueOf(count)}));
        }
        if (this.mSpec.originalable) {
            this.mOriginalLayout.setVisibility(0);
            updateOriginalState();
            return;
        }
        this.mOriginalLayout.setVisibility(4);
    }

    private void updateOriginalState() {
        this.mOriginal.setChecked(this.mOriginalEnable);
        if (countOverMaxSize() > 0 && this.mOriginalEnable) {
            IncapableDialog.newInstance("", getString(R.string.error_over_original_size, new Object[]{Integer.valueOf(this.mSpec.originalMaxSize)})).show(getSupportFragmentManager(), IncapableDialog.class.getName());
            this.mOriginal.setChecked(false);
            this.mOriginalEnable = false;
        }
    }

    private int countOverMaxSize() {
        int count = this.mSelectedCollection.count();
        int i = 0;
        for (int i2 = 0; i2 < count; i2++) {
            Item item = (Item) this.mSelectedCollection.asList().get(i2);
            if (item.isImage() && PhotoMetadataUtils.getSizeInMB(item.size) > ((float) this.mSpec.originalMaxSize)) {
                i++;
            }
        }
        return i;
    }

    public void onClick(View view) {
        String str = "extra_result_original_enable";
        if (view.getId() == R.id.button_preview) {
            view = new Intent(this, SelectedPreviewActivity.class);
            view.putExtra("extra_default_bundle", this.mSelectedCollection.getDataWithBundle());
            view.putExtra(str, this.mOriginalEnable);
            startActivityForResult(view, 23);
        } else if (view.getId() == R.id.button_apply) {
            view = new Intent();
            view.putParcelableArrayListExtra("extra_result_selection", (ArrayList) this.mSelectedCollection.asListOfUri());
            view.putStringArrayListExtra("extra_result_selection_path", (ArrayList) this.mSelectedCollection.asListOfString());
            view.putExtra(str, this.mOriginalEnable);
            setResult(-1, view);
            finish();
        } else if (view.getId() == R.id.originalLayout) {
            if (countOverMaxSize() > null) {
                String str2 = "";
                IncapableDialog.newInstance(str2, getString(R.string.error_over_original_count, new Object[]{Integer.valueOf(view), Integer.valueOf(this.mSpec.originalMaxSize)})).show(getSupportFragmentManager(), IncapableDialog.class.getName());
                return;
            }
            this.mOriginalEnable ^= 1;
            this.mOriginal.setChecked(this.mOriginalEnable);
            view = this.mSpec.onCheckedListener;
            if (view != null) {
                view.onCheck(this.mOriginalEnable);
            }
        } else if (view.getId() == R.id.button_back) {
            onBackPressed();
        }
    }

    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        this.mAlbumCollection.setStateCurrentSelection(i);
        this.mAlbumsAdapter.getCursor().moveToPosition(i);
        adapterView = Album.valueOf(this.mAlbumsAdapter.getCursor());
        if (!(adapterView.isAll() == null || SelectionSpec.getInstance().capture == null)) {
            adapterView.addCaptureCount();
        }
        onAlbumSelected(adapterView);
    }

    public void onAlbumLoad(Cursor cursor) {
        this.mAlbumsAdapter.swapCursor(cursor);
        new Handler(Looper.getMainLooper()).post(new WebSdkMatisseActivity$1(this, cursor));
    }

    public void onAlbumReset() {
        this.mAlbumsAdapter.swapCursor(null);
    }

    private void onAlbumSelected(Album album) {
        if (album.isAll() && album.isEmpty()) {
            this.mContainer.setVisibility(8);
            this.mEmptyView.setVisibility(0);
            return;
        }
        this.mContainer.setVisibility(0);
        this.mEmptyView.setVisibility(8);
        getSupportFragmentManager().beginTransaction().replace(R.id.container, MediaSelectionFragment.newInstance(album), MediaSelectionFragment.class.getSimpleName()).commitAllowingStateLoss();
    }

    public void onUpdate() {
        updateBottomToolbar();
        OnSelectedListener onSelectedListener = this.mSpec.onSelectedListener;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.mSelectedCollection.asListOfUri(), this.mSelectedCollection.asListOfString());
        }
    }

    public void onMediaClick(Album album, Item item, int i) {
        i = new Intent(this, AlbumPreviewActivity.class);
        i.putExtra("extra_album", album);
        i.putExtra("extra_item", item);
        i.putExtra("extra_default_bundle", this.mSelectedCollection.getDataWithBundle());
        i.putExtra("extra_result_original_enable", this.mOriginalEnable);
        startActivityForResult(i, 23);
    }

    public SelectedItemCollection provideSelectedItemCollection() {
        return this.mSelectedCollection;
    }

    public void capture() {
        MediaStoreCompat mediaStoreCompat = this.mMediaStoreCompat;
        if (mediaStoreCompat != null) {
            mediaStoreCompat.dispatchCaptureIntent(this, 24);
        }
    }
}
