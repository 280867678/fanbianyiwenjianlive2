package com.seven.movie.lvideo.mvp.ui.adapter;

import android.graphics.BitmapFactory;
import android.text.format.Formatter;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.TimeUtils;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub.UPLOAD;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import java.util.List;
import org.simple.eventbus.EventBus;

public class UploadVideoAdapter extends HLWBaseAdapter<HEditBean<UploadTask>, HLWBaseViewHolder> {
    private HEditHelper hEditHelper;
    UploadService mUploadService = ((UploadService) ARouterUtils.convertServiceForUri(UploadComponent.UPLOAD_SERVICE));

    public long getDownSize(int i, long j) {
        return (long) (((float) j) * (((float) i) / 100.0f));
    }

    public UploadVideoAdapter() {
        super(R.layout.item_upload_video);
    }

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, HEditBean<UploadTask> hEditBean) {
        UploadTask uploadTask = (UploadTask) hEditBean.getData();
        if (this.hEditHelper != null) {
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.img_edit);
            this.hEditHelper.bindItemView(imageView, hEditBean);
            final HEditBean<UploadTask> hEditBean2 = hEditBean;
            final UploadTask uploadTask2 = uploadTask;
            final HLWBaseViewHolder hLWBaseViewHolder2 = hLWBaseViewHolder;
            hLWBaseViewHolder.getView(R.id.rl_user_download).setOnClickListener(new HOnClickListener(100) {
                public void onMultiClick(View view) {
                    if (UploadVideoAdapter.this.hEditHelper.isEdit() != null) {
                        UploadVideoAdapter.this.hEditHelper.onEditOnClick(imageView, hEditBean2);
                    } else if (uploadTask2.getStatus() == 3) {
                        ((UploadTask) ((HEditBean) UploadVideoAdapter.this.getData().get(0)).getData()).setStatus(2);
                        hLWBaseViewHolder2.setText(R.id.tv_user_status, "");
                        UploadVideoAdapter.this.mUploadService.resetUpload(uploadTask2);
                    }
                }
            });
        }
        uploadVideo(hLWBaseViewHolder, uploadTask);
        ((ImageView) hLWBaseViewHolder.getView(R.id.iv_poster)).setImageBitmap(BitmapFactory.decodeFile(uploadTask.getImgLocalUrl()));
        hLWBaseViewHolder.setText(R.id.tv_card_video_duration, TimeUtils.stringForTime(uploadTask.getDuration() * 1000));
        hLWBaseViewHolder.setText(R.id.tv_title, uploadTask.getTitle());
        if (uploadTask.isLongVideo() != null) {
            hLWBaseViewHolder.setText(R.id.tv_type, uploadTask.getVodTypeNameList());
        } else {
            hLWBaseViewHolder.setText(R.id.tv_type, getTags(uploadTask.getTags()));
        }
        hLWBaseViewHolder.setProgress(R.id.pb_user, uploadTask.getProgress());
        hLWBaseViewHolder.setText(R.id.tv_new_size, Formatter.formatShortFileSize(this.mContext, uploadTask.getUploadSize()));
        hEditBean = R.id.tv_total_size;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("/");
        stringBuilder.append(Formatter.formatShortFileSize(this.mContext, uploadTask.getTotalSize()));
        hLWBaseViewHolder.setText(hEditBean, stringBuilder.toString());
    }

    public void uploadVideo(final HLWBaseViewHolder hLWBaseViewHolder, final UploadTask uploadTask) {
        final ProgressBar progressBar = (ProgressBar) hLWBaseViewHolder.getView(R.id.pb_user);
        this.mUploadService.setListener(new DownloadCallBack() {
            public void workOrdersuccess(UploadTask uploadTask) {
            }

            public void success(String str) {
                EventBus.getDefault().post(Integer.valueOf(uploadTask.getType()), UPLOAD.UPLOAD_SUCCESS);
            }

            public void onProgress(int i) {
                if (UploadVideoAdapter.this.getData() == null) {
                    return;
                }
                if (UploadVideoAdapter.this.getData().size() != 0) {
                    ((UploadTask) ((HEditBean) UploadVideoAdapter.this.getData().get(0)).getData()).setStatus(2);
                    hLWBaseViewHolder.setProgress(R.id.pb_user, i);
                    hLWBaseViewHolder.setText(R.id.tv_new_size, Formatter.formatShortFileSize(UploadVideoAdapter.this.mContext, (((long) i) * uploadTask.getTotalSize()) / 100));
                    progressBar.setProgressDrawable(ContextCompat.getDrawable(UploadVideoAdapter.this.mContext, R.drawable.bar_color_blue));
                }
            }

            public void onFail(String str) {
                if (UploadVideoAdapter.this.getData() == null) {
                    return;
                }
                if (UploadVideoAdapter.this.getData().size() != null) {
                    ((UploadTask) ((HEditBean) UploadVideoAdapter.this.getData().get(0)).getData()).setStatus(3);
                    hLWBaseViewHolder.setText(R.id.tv_user_status, "上传失败,请删除重试");
                    hLWBaseViewHolder.setTextColor(R.id.tv_user_status, ContextCompat.getColor(UploadVideoAdapter.this.mContext, R.color.down_progress_running));
                    hLWBaseViewHolder.setProgress(R.id.pb_user, R.color.down_progress_running);
                    progressBar.setProgressDrawable(ContextCompat.getDrawable(UploadVideoAdapter.this.mContext, R.drawable.bar_color_orange));
                    hLWBaseViewHolder.setProgress(R.id.pb_user, uploadTask.getProgress());
                }
            }
        });
    }

    public String getTags(List<String> list) {
        String str = "";
        for (int i = 0; i < list.size(); i++) {
            StringBuilder stringBuilder;
            if (i == list.size() - 1) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append((String) list.get(i));
                str = stringBuilder.toString();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append((String) list.get(i));
                stringBuilder.append(",");
                str = stringBuilder.toString();
            }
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
