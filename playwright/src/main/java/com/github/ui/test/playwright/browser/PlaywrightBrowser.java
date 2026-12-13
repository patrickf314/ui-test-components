package com.github.ui.test.playwright.browser;

import com.github.ui.test.core.browser.UiTestBrowser;
import com.github.ui.test.core.context.UiTestContext;
import com.github.ui.test.playwright.PlaywrightUiTestEnvironment;
import com.github.ui.test.playwright.context.PlaywrightContext;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class PlaywrightBrowser implements UiTestBrowser {

    private final PlaywrightUiTestEnvironment.Options options;
    private final Playwright playwright;
    private final Browser browser;

    @Override
    public UiTestContext createNewTestContext(String outputDirectory, String testName, Object properties) {
        var browserContext = browser.newContext(new Browser.NewContextOptions()
                .setPermissions(List.of(
                        "clipboard-read", "clipboard-write"
                ))
        );

        if (!options.isTracesDisabled()) {
            browserContext.tracing().start(
                    new Tracing.StartOptions()
                            .setScreenshots(true)
                            .setSnapshots(true)
                            .setSources(true)
            );
        }

        log.info("Created test context for {}", testName);
        return new PlaywrightContext(options, outputDirectory, testName, browserContext, properties);
    }

    @Override
    public void stop() {
        browser.close();
        playwright.close();
    }
}
