package p477jc.chatinput.record;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.support.p022v7.widget.AppCompatImageButton;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.Toast;
import co.tinode.tinodesdk.C1908R;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;
import p477jc.chatinput.listener.RecordVoiceListener;

/* renamed from: jc.chatinput.record.RecordVoiceButton */
/* loaded from: classes.dex */
public class RecordVoiceButton extends AppCompatImageButton {
    private static final int CANCEL_RECORD = 5;
    private static final int MIN_INTERVAL_TIME = 1000;
    private static final int RECORD_DENIED_STATUS = 1000;
    private static final int START_RECORD = 7;
    private static final String TAG = "RecordVoiceButton";
    public static boolean mIsPressed;
    private Context mContext;
    private RecordControllerView mControllerView;
    private int mDuration;
    private RecordVoiceListener mListener;
    private RecordVoiceBtnStyle mStyle;
    private ObtainDecibelThread mThread;
    private Handler mVolumeHandler;
    private File myRecAudioFile;
    private MediaRecorder recorder;
    private long startTime;
    private long time1;
    private Timer timer = new Timer();
    private boolean isTimerCanceled = false;
    private boolean mTimeUp = false;
    private final MyHandler myHandler = new MyHandler(this);
    private boolean mSetController = false;

    public void dismissDialog() {
    }

    public RecordVoiceButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        init(context, attributeSet);
    }

    public RecordVoiceButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.mStyle = RecordVoiceBtnStyle.parse(context, attributeSet);
        this.mVolumeHandler = new ShowVolumeHandler(this);
    }

    public void setRecordVoiceListener(RecordVoiceListener recordVoiceListener) {
        this.mListener = recordVoiceListener;
    }

    public void setVoiceFilePath(String str, String str2) {
        if (str == null || TextUtils.isEmpty(str) || str2 == null || TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("File path and file name must be set");
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.myRecAudioFile = new File(str, str2 + ".m4a");
        this.myRecAudioFile.setReadable(true, false);
        Log.i(TAG, "Create file success file path: " + this.myRecAudioFile.getAbsolutePath());
    }

    public String getRecordFile() {
        File file = this.myRecAudioFile;
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    private boolean isSdCardExist() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        setPressed(true);
        int action = motionEvent.getAction();
        if (action == 0) {
            float[] fArr = {0.5f, 0.6f, 0.7f, 0.8f, 0.9f, 1.0f, 1.1f, 1.2f, 1.3f, 1.25f, 1.2f, 1.15f, 1.1f, 1.0f};
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, "scaleX", fArr), ObjectAnimator.ofFloat(this, "scaleY", fArr));
            animatorSet.setDuration(150L);
            animatorSet.start();
            RecordControllerView recordControllerView = this.mControllerView;
            if (recordControllerView != null && !this.mSetController) {
                recordControllerView.setRecordButton(this);
                this.mSetController = true;
            }
            mIsPressed = true;
            this.time1 = System.currentTimeMillis();
            if (isSdCardExist()) {
                if (this.isTimerCanceled) {
                    this.timer = createTimer();
                }
                this.timer.schedule(new TimerTask() { // from class: jc.chatinput.record.RecordVoiceButton.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        Message obtainMessage = RecordVoiceButton.this.myHandler.obtainMessage();
                        obtainMessage.what = 7;
                        obtainMessage.sendToTarget();
                    }
                }, 500L);
            } else {
                Toast.makeText(getContext(), this.mContext.getString(C1908R.string.jccore_sdcard_not_exist_toast), 0).show();
                setPressed(false);
                mIsPressed = false;
                return false;
            }
        } else if (action == 1) {
            mIsPressed = false;
            setPressed(false);
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.time1;
            if (currentTimeMillis - j < 500) {
                cancelTimer();
                RecordControllerView recordControllerView2 = this.mControllerView;
                if (recordControllerView2 != null) {
                    recordControllerView2.resetState();
                }
                return true;
            } else if (currentTimeMillis - j < 1000) {
                RecordControllerView recordControllerView3 = this.mControllerView;
                if (recordControllerView3 != null) {
                    recordControllerView3.resetState();
                }
                cancelRecord();
            } else {
                RecordControllerView recordControllerView4 = this.mControllerView;
                if (recordControllerView4 != null) {
                    recordControllerView4.onActionUp();
                }
            }
        } else if (action == 2) {
            if (this.mThread == null) {
                this.mThread = new ObtainDecibelThread();
                this.mThread.start();
            }
            RecordControllerView recordControllerView5 = this.mControllerView;
            if (recordControllerView5 != null) {
                recordControllerView5.onActionMove(motionEvent.getRawX(), motionEvent.getY());
            }
        }
        return true;
    }

    private void cancelTimer() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer.purge();
            this.isTimerCanceled = true;
        }
    }

    private Timer createTimer() {
        this.timer = new Timer();
        this.isTimerCanceled = false;
        return this.timer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initDialogAndStartRecord() {
        startRecording();
    }

    public void finishRecord(boolean z) {
        cancelTimer();
        stopRecording();
        if (System.currentTimeMillis() - this.startTime < 1000) {
            Toast.makeText(getContext(), this.mContext.getString(C1908R.string.jccore_time_too_short_toast), 0).show();
            this.myRecAudioFile.delete();
            return;
        }
        File file = this.myRecAudioFile;
        if (file != null && file.exists()) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                FileInputStream fileInputStream = new FileInputStream(this.myRecAudioFile);
                mediaPlayer.setDataSource(fileInputStream.getFD());
                mediaPlayer.prepare();
                fileInputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.mDuration = mediaPlayer.getDuration() / 1000;
            if (this.mDuration < 1) {
                this.mDuration = 1;
            }
            RecordVoiceListener recordVoiceListener = this.mListener;
            if (recordVoiceListener != null && !z) {
                recordVoiceListener.onFinishRecord(this.myRecAudioFile, this.mDuration);
            }
        }
    }

    public void finishRecord() {
        RecordVoiceListener recordVoiceListener = this.mListener;
        if (recordVoiceListener != null) {
            recordVoiceListener.onFinishRecord(this.myRecAudioFile, this.mDuration);
        }
    }

    public void cancelRecord() {
        this.mTimeUp = false;
        cancelTimer();
        stopRecording();
        File file = this.myRecAudioFile;
        if (file != null) {
            file.delete();
        }
        RecordVoiceListener recordVoiceListener = this.mListener;
        if (recordVoiceListener != null) {
            recordVoiceListener.onCancelRecord();
        }
    }

    private void startRecording() {
        try {
            if (this.mListener != null) {
                this.mListener.onStartRecord();
            }
            if (this.mControllerView != null) {
                this.mControllerView.onActionDown();
            }
            this.recorder = new MediaRecorder();
            this.recorder.setAudioSource(1);
            this.recorder.setOutputFormat(2);
            this.recorder.setAudioEncoder(4);
            this.recorder.setOutputFile(this.myRecAudioFile.getAbsolutePath());
            this.myRecAudioFile.createNewFile();
            this.recorder.prepare();
            this.recorder.setOnErrorListener(new MediaRecorder.OnErrorListener() { // from class: jc.chatinput.record.RecordVoiceButton.2
                @Override // android.media.MediaRecorder.OnErrorListener
                public void onError(MediaRecorder mediaRecorder, int i, int i2) {
                    Log.i("RecordVoiceController", "recorder prepare failed!");
                }
            });
            this.recorder.start();
            this.startTime = System.currentTimeMillis();
        } catch (IOException e) {
            e.printStackTrace();
            Context context = this.mContext;
            Toast.makeText(context, context.getString(C1908R.string.jccore_illegal_state_toast), 0).show();
            cancelTimer();
            dismissDialog();
            ObtainDecibelThread obtainDecibelThread = this.mThread;
            if (obtainDecibelThread != null) {
                obtainDecibelThread.exit();
                this.mThread = null;
            }
            File file = this.myRecAudioFile;
            if (file != null) {
                file.delete();
            }
            this.recorder.release();
            this.recorder = null;
        } catch (NullPointerException e2) {
            e2.printStackTrace();
            Context context2 = this.mContext;
            Toast.makeText(context2, context2.getString(C1908R.string.jccore_aurora_record_voice_file_not_exist), 0).show();
        } catch (RuntimeException unused) {
            Context context3 = this.mContext;
            Toast.makeText(context3, context3.getString(C1908R.string.jccore_record_voice_permission_denied), 0).show();
            cancelTimer();
            dismissDialog();
            ObtainDecibelThread obtainDecibelThread2 = this.mThread;
            if (obtainDecibelThread2 != null) {
                obtainDecibelThread2.exit();
                this.mThread = null;
            }
            File file2 = this.myRecAudioFile;
            if (file2 != null) {
                file2.delete();
            }
            this.recorder.release();
            this.recorder = null;
        }
        this.mThread = new ObtainDecibelThread();
        this.mThread.start();
    }

    private void stopRecording() {
        ObtainDecibelThread obtainDecibelThread = this.mThread;
        if (obtainDecibelThread != null) {
            obtainDecibelThread.exit();
            this.mThread = null;
        }
        releaseRecorder();
    }

    public void releaseRecorder() {
        MediaRecorder mediaRecorder = this.recorder;
        if (mediaRecorder != null) {
            try {
                try {
                    mediaRecorder.stop();
                } catch (Exception unused) {
                    Log.d("RecordVoice", "Catch exception: stop recorder failed!");
                }
            } finally {
                this.recorder.release();
                this.recorder = null;
            }
        }
    }

    public void setRecordController(RecordControllerView recordControllerView) {
        this.mControllerView = recordControllerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc.chatinput.record.RecordVoiceButton$ObtainDecibelThread */
    /* loaded from: classes.dex */
    public class ObtainDecibelThread extends Thread {
        private volatile boolean running;

        private ObtainDecibelThread() {
            this.running = true;
        }

        public void exit() {
            this.running = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.running) {
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (RecordVoiceButton.this.recorder != null && this.running) {
                    try {
                        int maxAmplitude = RecordVoiceButton.this.recorder.getMaxAmplitude();
                        if (maxAmplitude != 0) {
                            int log = (int) ((Math.log(maxAmplitude) * 10.0d) / Math.log(10.0d));
                            if (log < 20) {
                                RecordVoiceButton.this.mVolumeHandler.sendEmptyMessage(0);
                            } else if (log < 26) {
                                RecordVoiceButton.this.mVolumeHandler.sendEmptyMessage(1);
                            } else if (log < 32) {
                                RecordVoiceButton.this.mVolumeHandler.sendEmptyMessage(2);
                            } else if (log < 38) {
                                RecordVoiceButton.this.mVolumeHandler.sendEmptyMessage(3);
                            } else {
                                RecordVoiceButton.this.mVolumeHandler.sendEmptyMessage(4);
                            }
                        }
                    } catch (RuntimeException e2) {
                        e2.printStackTrace();
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc.chatinput.record.RecordVoiceButton$ShowVolumeHandler */
    /* loaded from: classes.dex */
    public static class ShowVolumeHandler extends Handler {
        private final WeakReference<RecordVoiceButton> lButton;

        public ShowVolumeHandler(RecordVoiceButton recordVoiceButton) {
            this.lButton = new WeakReference<>(recordVoiceButton);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            this.lButton.get();
        }
    }

    /* renamed from: jc.chatinput.record.RecordVoiceButton$MyHandler */
    /* loaded from: classes.dex */
    private static class MyHandler extends Handler {
        private final WeakReference<RecordVoiceButton> lButton;

        public MyHandler(RecordVoiceButton recordVoiceButton) {
            this.lButton = new WeakReference<>(recordVoiceButton);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            RecordVoiceButton recordVoiceButton = this.lButton.get();
            if (recordVoiceButton != null && message.what == 7 && RecordVoiceButton.mIsPressed) {
                recordVoiceButton.initDialogAndStartRecord();
            }
        }
    }
}
