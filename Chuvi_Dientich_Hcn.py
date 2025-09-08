import sys

class Rectangle:
    def __init__(self, width, height):
        self.width = width
        self.height = height

    def area(self):
        return self.width * self.height

    def perimeter(self):
        return 2 * (self.width + self.height)

def is_positive_integer(value):
    try:
        num = int(value)
        return num > 0
    except ValueError:
        return False

if __name__ == "__main__":
    if len(sys.argv) != 3:
        sys.exit(1)

    x, y = sys.argv[1], sys.argv[2]

    if not (is_positive_integer(x) and is_positive_integer(y)):
        sys.exit(1)

    x, y = int(x), int(y)
    rect = Rectangle(x, y)

    print(f"Chu vi: {rect.perimeter()}")
    print(f"Diện tích: {rect.area()}")