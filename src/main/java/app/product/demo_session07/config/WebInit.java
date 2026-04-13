package app.product.demo_session07.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

/**
 * WebInit: Khởi tạo DispatcherServlet và cấu hình Multipart Upload
 * 
 * Cấu hình Upload File:
 * - TMP_FILE: Thư mục tạm (để trống = system temp)
 * - MAX_FILE_SIZE: Tối đa 5MB cho mỗi file
 * - MAX_REQUEST_SIZE: Tối đa 10MB cho toàn bộ request
 * - FILE_SIZE_THRESHOLD: 1MB - buffering trước khi viết disk
 */
public class WebInit extends AbstractAnnotationConfigDispatcherServletInitializer {
    
    // Thư mục tạm (để trống = sử dụng system default)
    private final String TMP_FILE = "";
    
    // Tối đa 5MB cho mỗi file
    private final long MAX_FILE_SIZE = 5 * 1024 * 1024L;
    
    // Tối đa 10MB cho toàn bộ request
    private final long MAX_REQUEST_SIZE = 10 * 1024 * 1024L;
    
    // Threshold: 1MB (nếu file > 1MB sẽ buffering trước khi viết disk)
    private final Integer FILE_SIZE_THRESHOLD = 1 * 1024 * 1024;
    
    @Override
    protected Class<?> @Nullable [] getRootConfigClasses() {
        return new Class[0];
    }

    @Override
    protected Class<?> @Nullable [] getServletConfigClasses() {
        return new Class[]{WebConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        registration.setMultipartConfig(
            new MultipartConfigElement(TMP_FILE, MAX_FILE_SIZE, MAX_REQUEST_SIZE, FILE_SIZE_THRESHOLD)
        );
    }
}
