package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.UploadExplanationModule;
import com.seven.movie.lvideo.mvp.ui.activity.UploadExplanationActivity;
import dagger.Component;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Component(dependencies = {AppComponent.class}, modules = {UploadExplanationModule.class})
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/lvideo/di/component/UploadExplanationComponent;", "", "inject", "", "activity", "Lcom/seven/movie/lvideo/mvp/ui/activity/UploadExplanationActivity;", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes13.dex */
public interface UploadExplanationComponent {
    void inject(@NotNull UploadExplanationActivity uploadExplanationActivity);
}
