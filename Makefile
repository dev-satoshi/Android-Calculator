.PHONY: install run devices emulator

# デバイス一覧を表示
devices:
	adb devices

# エミュレータを起動
emulator:
	emulator -avd Pixel_6_API_35

# アプリをインストール
install:
	./gradlew installDebug

# アプリを起動
run:
	adb shell am start -n com.example.calculator/.MainActivity

# インストールして起動
install-run: install run

# テストを実行
test:
	./gradlew test
