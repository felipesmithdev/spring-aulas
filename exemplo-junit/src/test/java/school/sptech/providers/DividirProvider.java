package school.sptech.providers;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.support.ParameterDeclarations;

import java.security.cert.Extension;
import java.util.stream.Stream;

public class DividirProvider implements ArgumentsProvider {
    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
        return Stream.of(
                Arguments.of(10.0, 5.0, 2.0),
                Arguments.of(20.0, 2.0, 10.0)
        );
    }
}
