package p477jc.chatinput.photo;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.provider.MediaStore;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0232f;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import co.tinode.tinodesdk.C1908R;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p477jc.chatinput.listener.OnFileSelectedListener;
import p477jc.chatinput.model.FileItem;
import p477jc.chatinput.model.VideoItem;

/* renamed from: jc.chatinput.photo.SelectPhotoView */
/* loaded from: classes.dex */
public class SelectPhotoView extends FrameLayout {
    private static final int MSG_WHAT_SCAN_FAILED = 0;
    private static final int MSG_WHAT_SCAN_SUCCESS = 1;
    private Context mContext;
    private long mLastUpdateTime;
    private Handler mMediaHandler;
    private OnFileSelectedListener mOnFileSelectedListener;
    private PhotoAdapter mPhotoAdapter;
    private ProgressBar mProgressBar;
    private RecyclerView mRvPhotos;
    private HashMap<String, Integer> mMedias = new HashMap<>();
    private List<FileItem> mFileItems = new ArrayList();

    public SelectPhotoView(@AbstractC0208af Context context) {
        super(context);
        init(context, null);
    }

    public SelectPhotoView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public SelectPhotoView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, @AbstractC0232f int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        inflate(context, C1908R.C1912layout.jccore_layout_chatinput_selectphoto, this);
        this.mContext = context;
        this.mProgressBar = (ProgressBar) findViewById(C1908R.C1911id.aurora_progressbar_selectphoto);
        this.mRvPhotos = (RecyclerView) findViewById(C1908R.C1911id.aurora_recyclerview_selectphoto);
        this.mRvPhotos.setLayoutManager(new LinearLayoutManager(context, 0, false));
        this.mRvPhotos.setHasFixedSize(true);
        this.mMediaHandler = new MediaHandler(this);
    }

    public void initData() {
        if (hasPermission()) {
            this.mProgressBar.setVisibility(0);
            new Thread(new Runnable() { // from class: jc.chatinput.photo.SelectPhotoView.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!SelectPhotoView.this.getPhotos() || !SelectPhotoView.this.getVideos()) {
                        SelectPhotoView.this.mMediaHandler.sendEmptyMessage(0);
                        return;
                    }
                    Collections.sort(SelectPhotoView.this.mFileItems);
                    SelectPhotoView.this.mMediaHandler.sendEmptyMessage(1);
                }
            }).start();
        }
    }

    private boolean hasPermission() {
        return Build.VERSION.SDK_INT < 23 || this.mContext.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
    }

    public void updateData() {
        if (!hasPermission()) {
            return;
        }
        if ((this.mLastUpdateTime != 0 && System.currentTimeMillis() - this.mLastUpdateTime >= 30000) || this.mFileItems.size() == 0) {
            new Thread(new Runnable() { // from class: jc.chatinput.photo.SelectPhotoView.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!SelectPhotoView.this.getPhotos() || !SelectPhotoView.this.getVideos()) {
                        SelectPhotoView.this.mMediaHandler.sendEmptyMessage(0);
                        return;
                    }
                    Collections.sort(SelectPhotoView.this.mFileItems);
                    SelectPhotoView.this.mMediaHandler.sendEmptyMessage(1);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getPhotos() {
        Cursor query = getContext().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_data", "_display_name", "_size", "date_added"}, null, null, "date_added desc");
        if (query == null) {
            return false;
        }
        if (query.getCount() != 0) {
            while (query.moveToNext()) {
                String string = query.getString(query.getColumnIndex("_data"));
                if (new File(string).exists()) {
                    String string2 = query.getString(query.getColumnIndex("_display_name"));
                    String string3 = query.getString(query.getColumnIndex("_size"));
                    String string4 = query.getString(query.getColumnIndex("date_added"));
                    if (!this.mMedias.containsKey(string2)) {
                        this.mMedias.put(string2, 1);
                        FileItem fileItem = new FileItem(string, string2, string3, string4);
                        fileItem.setType(FileItem.Type.Image);
                        this.mFileItems.add(fileItem);
                    }
                }
            }
        }
        query.close();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getVideos() {
        Cursor query = getContext().getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_data", "duration", "_size", "_display_name", "date_added"}, null, null, null);
        if (query == null) {
            return false;
        }
        if (query.getCount() != 0) {
            while (query.moveToNext()) {
                String string = query.getString(query.getColumnIndex("_data"));
                if (new File(string).exists()) {
                    String string2 = query.getString(query.getColumnIndex("_display_name"));
                    String string3 = query.getString(query.getColumnIndex("date_added"));
                    String string4 = query.getString(query.getColumnIndex("_size"));
                    long j = query.getLong(query.getColumnIndex("duration"));
                    if (!this.mMedias.containsKey(string2)) {
                        this.mMedias.put(string2, 1);
                        VideoItem videoItem = new VideoItem(string, string2, string4, string3, j / 1000);
                        videoItem.setType(FileItem.Type.Video);
                        this.mFileItems.add(videoItem);
                    }
                }
            }
        }
        query.close();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: jc.chatinput.photo.SelectPhotoView$MediaHandler */
    /* loaded from: classes.dex */
    public static class MediaHandler extends Handler {
        WeakReference<SelectPhotoView> mViewReference;

        MediaHandler(SelectPhotoView selectPhotoView) {
            this.mViewReference = new WeakReference<>(selectPhotoView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            SelectPhotoView selectPhotoView = this.mViewReference.get();
            if (selectPhotoView != null) {
                selectPhotoView.mProgressBar.setVisibility(8);
                int i = message.what;
                if (i == 0) {
                    Toast.makeText(selectPhotoView.mContext, selectPhotoView.mContext.getString(C1908R.string.jccore_sdcard_not_prepare_toast), 0).show();
                } else if (i == 1) {
                    selectPhotoView.mLastUpdateTime = System.currentTimeMillis();
                    if (selectPhotoView.mPhotoAdapter == null) {
                        selectPhotoView.mPhotoAdapter = new PhotoAdapter(selectPhotoView.mFileItems);
                        selectPhotoView.mRvPhotos.setAdapter(selectPhotoView.mPhotoAdapter);
                    } else {
                        selectPhotoView.mPhotoAdapter.notifyDataSetChanged();
                    }
                    selectPhotoView.mPhotoAdapter.setOnPhotoSelectedListener(selectPhotoView.mOnFileSelectedListener);
                }
            }
        }
    }

    public List<FileItem> getSelectFiles() {
        PhotoAdapter photoAdapter = this.mPhotoAdapter;
        if (photoAdapter == null) {
            return null;
        }
        return photoAdapter.getSelectedFiles();
    }

    public void resetCheckState() {
        this.mPhotoAdapter.resetCheckedState();
    }

    public void setOnFileSelectedListener(OnFileSelectedListener onFileSelectedListener) {
        this.mOnFileSelectedListener = onFileSelectedListener;
    }
}
