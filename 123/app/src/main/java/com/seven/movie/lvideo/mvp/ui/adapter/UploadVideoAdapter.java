package com.seven.movie.lvideo.mvp.ui.adapter;

import android.graphics.BitmapFactory;
import android.text.format.Formatter;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.TimeUtils;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import java.util.List;
import org.simple.eventbus.EventBus;

/* loaded from: classes14.dex */
public class UploadVideoAdapter extends HLWBaseAdapter<HEditBean<UploadTask>, HLWBaseViewHolder> {
    private HEditHelper hEditHelper;
    UploadService mUploadService = (UploadService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SERVICE);

    public long getDownSize(int i, long j) {
        return ((float) j) * (i / 100.0f);
    }

    public UploadVideoAdapter() {
        super(R.layout.item_upload_video);
    }

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final HLWBaseViewHolder hLWBaseViewHolder, final HEditBean<UploadTask> hEditBean) {
        final UploadTask data = hEditBean.getData();
        if (this.hEditHelper != null) {
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.img_edit);
            this.hEditHelper.bindItemView(imageView, hEditBean);
            hLWBaseViewHolder.getView(R.id.rl_user_download).setOnClickListener(new HOnClickListener(100) { // from class: com.seven.movie.lvideo.mvp.ui.adapter.UploadVideoAdapter.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    if (UploadVideoAdapter.this.hEditHelper.isEdit()) {
                        UploadVideoAdapter.this.hEditHelper.onEditOnClick(imageView, hEditBean);
                    } else if (data.getStatus() == 3) {
                        UploadVideoAdapter.this.getData().get(0).getData().setStatus(2);
                        hLWBaseViewHolder.setText(R.id.tv_user_status, "");
                        UploadVideoAdapter.this.mUploadService.resetUpload(data);
                    }
                }
            });
        }
        uploadVideo(hLWBaseViewHolder, data);
        ((ImageView) hLWBaseViewHolder.getView(R.id.iv_poster)).setImageBitmap(BitmapFactory.decodeFile(data.getImgLocalUrl()));
        hLWBaseViewHolder.setText(R.id.tv_card_video_duration, TimeUtils.stringForTime(data.getDuration() * 1000));
        hLWBaseViewHolder.setText(R.id.tv_title, data.getTitle());
        if (data.isLongVideo()) {
            hLWBaseViewHolder.setText(R.id.tv_type, data.getVodTypeNameList());
        } else {
            hLWBaseViewHolder.setText(R.id.tv_type, getTags(data.getTags()));
        }
        hLWBaseViewHolder.setProgress(R.id.pb_user, data.getProgress());
        hLWBaseViewHolder.setText(R.id.tv_new_size, Formatter.formatShortFileSize(this.mContext, data.getUploadSize()));
        int i = R.id.tv_total_size;
        hLWBaseViewHolder.setText(i, "/" + Formatter.formatShortFileSize(this.mContext, data.getTotalSize()));
    }

    public void uploadVideo(final HLWBaseViewHolder hLWBaseViewHolder, final UploadTask uploadTask) {
        final ProgressBar progressBar = (ProgressBar) hLWBaseViewHolder.getView(R.id.pb_user);
        this.mUploadService.setListener(new DownloadCallBack() { // from class: com.seven.movie.lvideo.mvp.ui.adapter.UploadVideoAdapter.2
            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void workOrdersuccess(UploadTask uploadTask2) {
            }

            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void success(String str) {
                EventBus.getDefault().post(Integer.valueOf(uploadTask.getType()), EventBusHub.UPLOAD.UPLOAD_SUCCESS);
            }

            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void onProgress(int i) {
                if (UploadVideoAdapter.this.getData() != null && UploadVideoAdapter.this.getData().size() != 0) {
                    UploadVideoAdapter.this.getData().get(0).getData().setStatus(2);
                    hLWBaseViewHolder.setProgress(R.id.pb_user, i);
                    hLWBaseViewHolder.setText(R.id.tv_new_size, Formatter.formatShortFileSize(((BaseQuickAdapter) UploadVideoAdapter.this).mContext, (i * uploadTask.getTotalSize()) / 100));
                    progressBar.setProgressDrawable(ContextCompat.getDrawable(((BaseQuickAdapter) UploadVideoAdapter.this).mContext, R.drawable.bar_color_blue));
                }
            }

            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void onFail(String str) {
                if (UploadVideoAdapter.this.getData() != null && UploadVideoAdapter.this.getData().size() != 0) {
                    UploadVideoAdapter.this.getData().get(0).getData().setStatus(3);
                    hLWBaseViewHolder.setText(R.id.tv_user_status, "上传失败,请删除重试");
                    hLWBaseViewHolder.setTextColor(R.id.tv_user_status, ContextCompat.getColor(((BaseQuickAdapter) UploadVideoAdapter.this).mContext, R.color.down_progress_running));
                    hLWBaseViewHolder.setProgress(R.id.pb_user, R.color.down_progress_running);
                    progressBar.setProgressDrawable(ContextCompat.getDrawable(((BaseQuickAdapter) UploadVideoAdapter.this).mContext, R.drawable.bar_color_orange));
                    hLWBaseViewHolder.setProgress(R.id.pb_user, uploadTask.getProgress());
                }
            }
        });
    }

    public String getTags(List<String> list) {
        String str = "";
        for (int i = 0; i < list.size(); i++) {
            str = i == list.size() - 1 ? str + list.get(i) : str + list.get(i) + ",";
        }
        return str;
    }

    public int getProgress(long j, long j2) {
        return (int) ((j * 100) / j2);
    }

    public int getProgressDrawable(int i) {
        int i2 = R.drawable.bar_color_grey;
        if (i != 0) {
            if (i != 12) {
                if (i == 2) {
                    return R.drawable.bar_color_blue;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            switch (i) {
                                case 8:
                                    break;
                                case 9:
                                    break;
                                case 10:
                                    break;
                                default:
                                    return i2;
                            }
                        }
                    }
                    return R.drawable.bar_color_grey;
                }
            }
            return R.drawable.bar_color_red;
        }
        return R.drawable.bar_color_orange;
    }
}
