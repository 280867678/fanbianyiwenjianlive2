package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobCancellingNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/selects/SelectBuilderImpl$SelectOnCancelling;", "Lkotlinx/coroutines/JobCancellingNode;", "Lkotlinx/coroutines/Job;", "job", "(Lkotlinx/coroutines/selects/SelectBuilderImpl;Lkotlinx/coroutines/Job;)V", "invoke", "", "cause", "", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
final class SelectBuilderImpl$SelectOnCancelling extends JobCancellingNode<Job> {
    final /* synthetic */ SelectBuilderImpl this$0;

    public SelectBuilderImpl$SelectOnCancelling(@NotNull SelectBuilderImpl selectBuilderImpl, Job job) {
        this.this$0 = selectBuilderImpl;
        super(job);
    }

    public void invoke(@Nullable Throwable th) {
        if (this.this$0.trySelect() != null) {
            this.this$0.resumeSelectWithException(this.job.getCancellationException());
        }
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SelectOnCancelling[");
        stringBuilder.append(this.this$0);
        stringBuilder.append(']');
        return stringBuilder.toString();
    }
}
