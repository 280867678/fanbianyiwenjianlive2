package kotlin.reflect.jvm.internal;

import com.seven.movie.common.utils.IOUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/Class;", "invoke"}, k = 3, mv = {1, 4, 0})
final class KPackageImpl$Data$multifileFacade$2 extends Lambda implements Function0<Class<?>> {
    final /* synthetic */ Data this$0;

    KPackageImpl$Data$multifileFacade$2(Data data) {
        this.this$0 = data;
        super(0);
    }

    @Nullable
    public final Class<?> invoke() {
        String multifileClassName;
        ReflectKotlinClass access$getKotlinClass$p = this.this$0.getKotlinClass();
        if (access$getKotlinClass$p != null) {
            KotlinClassHeader classHeader = access$getKotlinClass$p.getClassHeader();
            if (classHeader != null) {
                multifileClassName = classHeader.getMultifileClassName();
                if (multifileClassName != null) {
                    return null;
                }
                if ((multifileClassName.length() <= 0 ? 1 : null) == null) {
                    return this.this$0.this$0.getJClass().getClassLoader().loadClass(StringsKt__StringsJVMKt.replace$default(multifileClassName, (char) IOUtils.DIR_SEPARATOR_UNIX, '.', false, 4, null));
                }
                return null;
            }
        }
        multifileClassName = null;
        if (multifileClassName != null) {
            return null;
        }
        if (multifileClassName.length() <= 0) {
        }
        if ((multifileClassName.length() <= 0 ? 1 : null) == null) {
            return null;
        }
        return this.this$0.this$0.getJClass().getClassLoader().loadClass(StringsKt__StringsJVMKt.replace$default(multifileClassName, (char) IOUtils.DIR_SEPARATOR_UNIX, '.', false, 4, null));
    }
}
